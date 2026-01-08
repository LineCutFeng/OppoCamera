package com.oplus.gallery.photo_page.ui.section.castingsection;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.ViewCompat;
import androidx.media3.common.C;
import androidx.recyclerview.widget.COUIRecyclerView;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.cardview.COUICardView;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.emptyview.COUIEmptyStateView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.oplus.aiunit.vision.abf;
import com.oplus.aiunit.vision.anj;
import com.oplus.aiunit.vision.bbf;
import com.oplus.aiunit.vision.cfi;
import com.oplus.aiunit.vision.cz2;
import com.oplus.aiunit.vision.dbf;
import com.oplus.aiunit.vision.e3f;
import com.oplus.aiunit.vision.f3f;
import com.oplus.aiunit.vision.h31;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.nt;
import com.oplus.aiunit.vision.q5a;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.t5a;
import com.oplus.aiunit.vision.w8b;
import com.oplus.aiunit.vision.x5a;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zaf;
import com.oplus.aiunit.vision.zt4;
import com.oplus.aiunit.vision.zy2;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.dialog.base.GalleryBottomSheetDialog;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$raw;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListAdapter;
import com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog;
import com.support.appcompat.R$color;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: PhotoCastingDeviceListDialog.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog;", "Lcom/oplus/gallery/foundation/ui/dialog/base/GalleryBottomSheetDialog;", com.baidu.mapauto.auth.net.a.b, "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,681:1\n1#2:682\n1855#3,2:683\n*S KotlinDebug\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog\n*L\n482#1:683,2\n*E\n"})
/* loaded from: classes9.dex */
public final class PhotoCastingDeviceListDialog extends GalleryBottomSheetDialog {
    public static final PathInterpolator A = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    /* renamed from: a  reason: collision with root package name */
    public final Context f14341a;
    public int c;
    public final a g;
    public PhotoCastingDeviceListAdapter k;
    public final COUIToolbar m;
    public FrameLayout n;
    public COUICardView o;
    public COUIRecyclerView p;
    public COUIEmptyStateView q;
    public LinearLayout r;
    public EffectiveAnimationView s;
    public final COUIButton t;
    public final COUIButton u;
    public final COUIButton v;
    public final ValueAnimator y;
    public final ValueAnimator z;
    public final Handler b = new Handler(Looper.getMainLooper());
    public int d = -1;
    public final ArrayList e = new ArrayList();
    public final ArrayList f = new ArrayList();
    public final b h = new b(this);
    public final bbf i = new bbf(this);
    public final h31 j = new h31(this, 5);
    public long l = -1;
    public final Lazy w = LazyKt.lazy(new abf(this));
    public final Lazy x = LazyKt.lazy(dbf.INSTANCE);

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes9.dex */
    public static final class a extends Enum<a> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;
        public static final a ON_CREATE = new a("ON_CREATE", 0);
        public static final a ON_RESUME = new a("ON_RESUME", 1);
        public static final a USER_RETRY = new a("USER_RETRY", 2);

        private static final /* synthetic */ a[] $values() {
            return new a[]{ON_CREATE, ON_RESUME, USER_RETRY};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private a(String str, int i) {
        }

        public static EnumEntries<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function1<PhotoCastingDeviceListAdapter.c, Unit> {
        final /* synthetic */ PhotoCastingDeviceListDialog this$0;

        /* compiled from: PhotoCastingDeviceListDialog.kt */
        /* loaded from: classes9.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ x5a $castService;
            final /* synthetic */ PhotoCastingDeviceListAdapter.c $viewData;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(x5a x5a, PhotoCastingDeviceListAdapter.c cVar) {
                super(0);
                this.$castService = x5a;
                this.$viewData = cVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                this.$castService.q(this.$viewData.b);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            super(1);
            this.this$0 = photoCastingDeviceListDialog;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PhotoCastingDeviceListAdapter.c cVar) {
            invoke(cVar);
            return Unit.INSTANCE;
        }

        public final void invoke(PhotoCastingDeviceListAdapter.c cVar) {
            x5a j6;
            Intrinsics.checkNotNullParameter(cVar, "viewData");
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.this$0;
            PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
            photoCastingDeviceListDialog.j();
            q5a e = this.this$0.e();
            if (e != null && (j6 = e.j6()) != null) {
                kg8.e("CastListDialog", "showList itemClickListener, isCasting:" + j6.L5(), null);
                if (j6.L5()) {
                    j6.C3(new a(j6, cVar), false, false);
                } else {
                    j6.q(cVar.b);
                }
            }
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    /* loaded from: classes9.dex */
    public static final class c extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoCastingDeviceListDialog f14342a;

        public c(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            this.f14342a = photoCastingDeviceListDialog;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14342a;
            COUICardView cOUICardView = photoCastingDeviceListDialog.o;
            boolean z = false;
            if (cOUICardView != null && cOUICardView.getVisibility() == 0) {
                z = true;
            }
            if (!z && !photoCastingDeviceListDialog.z.isRunning()) {
                photoCastingDeviceListDialog.z.start();
            }
            photoCastingDeviceListDialog.y.removeListener(this);
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$startSearch$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n1#2:682\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class d extends AnimatorListenerAdapter {
        public static final /* synthetic */ int b = 0;

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoCastingDeviceListDialog f14343a;

        /* compiled from: PhotoCastingDeviceListDialog.kt */
        /* loaded from: classes9.dex */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PhotoCastingDeviceListDialog f14344a;

            public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
                this.f14344a = photoCastingDeviceListDialog;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                super.onAnimationEnd(animator);
                this.f14344a.y.removeListener(this);
                kg8.e("CastListDialog", "startSearch deviceContent reverse ->searchAnim start onAnimationEnd", null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                super.onAnimationStart(animator);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14344a;
                LinearLayout linearLayout = photoCastingDeviceListDialog.r;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                EffectiveAnimationView effectiveAnimationView = photoCastingDeviceListDialog.s;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.resumeAnimation();
                }
                kg8.e("CastListDialog", "startSearch deviceContent reverse ->searchAnim start onAnimationStart", null);
            }
        }

        public d(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            this.f14343a = photoCastingDeviceListDialog;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14343a;
            COUICardView cOUICardView = photoCastingDeviceListDialog.o;
            if (cOUICardView != null) {
                cOUICardView.setVisibility(8);
            }
            photoCastingDeviceListDialog.z.removeListener(this);
            kg8.e("CastListDialog", "startSearch deviceContent reverse ->searchAnim onAnimationEnd", null);
            photoCastingDeviceListDialog.y.addListener(new a(photoCastingDeviceListDialog));
            COUICardView cOUICardView2 = photoCastingDeviceListDialog.o;
            if (cOUICardView2 != null) {
                ViewCompat.postOnAnimation(cOUICardView2, new w8b(photoCastingDeviceListDialog, 4));
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            kg8.e("CastListDialog", "startSearch deviceContent reverse ->searchAnim onAnimationStart", null);
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    @SourceDebugExtension({"SMAP\nPhotoCastingDeviceListDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoCastingDeviceListDialog.kt\ncom/oplus/gallery/photo_page/ui/section/castingsection/PhotoCastingDeviceListDialog$startSearch$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,681:1\n1#2:682\n*E\n"})
    /* loaded from: classes9.dex */
    public static final class e extends AnimatorListenerAdapter {
        public static final /* synthetic */ int b = 0;

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoCastingDeviceListDialog f14345a;

        /* compiled from: PhotoCastingDeviceListDialog.kt */
        /* loaded from: classes9.dex */
        public static final class a extends AnimatorListenerAdapter {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ PhotoCastingDeviceListDialog f14346a;

            public a(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
                this.f14346a = photoCastingDeviceListDialog;
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                super.onAnimationEnd(animator);
                this.f14346a.y.removeListener(this);
                kg8.e("CastListDialog", "startSearch noDevice reverse ->searchAnim start onAnimationEnd", null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animation");
                super.onAnimationStart(animator);
                PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14346a;
                LinearLayout linearLayout = photoCastingDeviceListDialog.r;
                if (linearLayout != null) {
                    linearLayout.setVisibility(0);
                }
                EffectiveAnimationView effectiveAnimationView = photoCastingDeviceListDialog.s;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.resumeAnimation();
                }
                kg8.e("CastListDialog", "startSearch noDevice reverse ->searchAnim start onAnimationStart", null);
            }
        }

        public e(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            this.f14345a = photoCastingDeviceListDialog;
        }

        @Override // android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator, boolean z) {
            COUIEmptyStateView cOUIEmptyStateView;
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator, z);
            kg8.e("CastListDialog", "startSearch noDevice reverse ->searchAnim onAnimationEnd", null);
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14345a;
            if (z && (cOUIEmptyStateView = photoCastingDeviceListDialog.q) != null) {
                cOUIEmptyStateView.setVisibility(8);
            }
            photoCastingDeviceListDialog.y.removeListener(this);
            photoCastingDeviceListDialog.y.addListener(new a(photoCastingDeviceListDialog));
            COUICardView cOUICardView = photoCastingDeviceListDialog.o;
            if (cOUICardView != null) {
                ViewCompat.postOnAnimation(cOUICardView, new cz2(photoCastingDeviceListDialog, 5));
            }
        }
    }

    /* compiled from: PhotoCastingDeviceListDialog.kt */
    /* loaded from: classes9.dex */
    public static final class f extends AnimatorListenerAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ PhotoCastingDeviceListDialog f14347a;

        public f(PhotoCastingDeviceListDialog photoCastingDeviceListDialog) {
            this.f14347a = photoCastingDeviceListDialog;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationEnd(animator);
            this.f14347a.y.removeListener(this);
            kg8.e("CastListDialog", "startSearch ->searchAnim start onAnimationEnd", null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            Intrinsics.checkNotNullParameter(animator, "animation");
            super.onAnimationStart(animator);
            PhotoCastingDeviceListDialog photoCastingDeviceListDialog = this.f14347a;
            LinearLayout linearLayout = photoCastingDeviceListDialog.r;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            EffectiveAnimationView effectiveAnimationView = photoCastingDeviceListDialog.s;
            if (effectiveAnimationView != null) {
                effectiveAnimationView.playAnimation();
            }
        }
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PhotoCastingDeviceListDialog(com.oplus.gallery.basebiz.uikit.activity.BaseActivity r7) {
        /*
        // Method dump skipped, instructions count: 320
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.ui.section.castingsection.PhotoCastingDeviceListDialog.<init>(com.oplus.gallery.basebiz.uikit.activity.BaseActivity):void");
    }

    public static void g(PhotoCastingDeviceListDialog photoCastingDeviceListDialog, ArrayList arrayList, t5a t5a, t5a t5a2, int i) {
        Integer num;
        String str;
        x5a j6;
        if ((i & 2) != 0) {
            t5a = null;
        }
        if ((i & 4) != 0) {
            t5a2 = null;
        }
        photoCastingDeviceListDialog.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            PhotoCastingDeviceListAdapter.c cVar = (PhotoCastingDeviceListAdapter.c) it.next();
            cVar.d = 1.0f;
            boolean z = true;
            cVar.g = true;
            cVar.c = null;
            cVar.e = 1.0f;
            cVar.f = 1.0f;
            StringBuilder sb = new StringBuilder("resetViewData vdDevice=");
            t5a t5a3 = cVar.b;
            sb.append(t5a3.hashCode());
            sb.append(", connectingCastDevice=");
            if (t5a != null) {
                num = Integer.valueOf(t5a.hashCode());
            } else {
                num = null;
            }
            yn.c(sb, num, "CastListDialog", null);
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            if (Intrinsics.areEqual(r8j.g(context, null, "sp_key_last_device_unique_key", null), t5a3.b())) {
                cVar.c = photoCastingDeviceListDialog.getContext().getResources().getString(R$string.picture_cast_connect_state_recently);
            }
            if (t5a != null) {
                cVar.g = false;
                if (Intrinsics.areEqual(t5a3.b(), t5a.b())) {
                    cVar.d = 1.0f;
                    cVar.c = photoCastingDeviceListDialog.getContext().getResources().getString(R$string.picture_cast_connect_state_connecting);
                    cVar.e = 1.0f;
                    cVar.f = 1.0f;
                    Context context2 = zt4.f13129a;
                    if (context2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("context");
                        context2 = null;
                    }
                    r8j.l(context2, null, "sp_key_last_device_unique_key", t5a3.b());
                } else {
                    cVar.d = 0.3f;
                    cVar.e = 0.3f;
                    cVar.f = 0.3f;
                }
            }
            q5a e2 = photoCastingDeviceListDialog.e();
            if (e2 == null || (j6 = e2.j6()) == null || !j6.k8(t5a3)) {
                z = false;
            }
            if (z) {
                cVar.g = false;
                cVar.d = 1.0f;
                cVar.c = photoCastingDeviceListDialog.getContext().getResources().getString(R$string.picture_cast_connect_state_connected);
            } else {
                String b2 = t5a3.b();
                if (t5a2 != null) {
                    str = t5a2.b();
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(b2, str)) {
                    cVar.g = false;
                    cVar.d = 0.3f;
                    cVar.e = 0.3f;
                    cVar.f = 0.3f;
                    cVar.c = photoCastingDeviceListDialog.getContext().getResources().getString(R$string.picture_cast_connect_state_failed);
                }
            }
        }
    }

    public final q5a e() {
        return (q5a) this.w.getValue();
    }

    public final void f(boolean z, boolean z2) {
        int i;
        int i2;
        COUIButton cOUIButton = this.t;
        if (cOUIButton != null) {
            cOUIButton.setOnClickListener(new anj(this, 2));
            if (z || z2) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            cOUIButton.setVisibility(i2);
        }
        COUIButton cOUIButton2 = this.u;
        if (cOUIButton2 != null) {
            cOUIButton2.setOnClickListener(new e3f(this, 1));
            if (z || z2) {
                i = 8;
            } else {
                i = 0;
            }
            cOUIButton2.setVisibility(i);
        }
        COUIButton cOUIButton3 = this.v;
        if (cOUIButton3 == null) {
            return;
        }
        if (z2) {
            cOUIButton3.setVisibility(0);
            cOUIButton3.setDrawableColor(cOUIButton3.getContext().getColor(R$color.coui_color_additional_red));
            cOUIButton3.setOnClickListener(new f3f(this, 2));
        } else if (z) {
            cOUIButton3.setVisibility(0);
            cOUIButton3.setText(cOUIButton3.getResources().getString(R$string.picture_cast_operation_retry));
            cOUIButton3.setDrawableColor(COUIContextUtil.getAttrColor(this.f14341a, R$attr.gColorPrimary));
            cOUIButton3.setOnClickListener(new zaf(this, 0));
        } else {
            cOUIButton3.setVisibility(8);
        }
    }

    public final void h(boolean z) {
        boolean z2;
        boolean z3;
        x5a j6;
        boolean z4;
        int size = this.e.size();
        long currentTimeMillis = System.currentTimeMillis() - this.l;
        kg8.e("CastListDialog", "showList size=" + size + " searchTime=" + currentTimeMillis, null);
        if (size > 0) {
            if (!z) {
                if (2000 > currentTimeMillis || currentTimeMillis >= 15001) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                if (!z4) {
                    return;
                }
            }
            if (this.k == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                PhotoCastingDeviceListAdapter photoCastingDeviceListAdapter = new PhotoCastingDeviceListAdapter(context);
                photoCastingDeviceListAdapter.b = new b(this);
                this.k = photoCastingDeviceListAdapter;
                COUIRecyclerView cOUIRecyclerView = this.p;
                if (cOUIRecyclerView != null) {
                    cOUIRecyclerView.setAdapter(photoCastingDeviceListAdapter);
                }
                Unit unit = Unit.INSTANCE;
            }
            k("showList");
            COUIRecyclerView cOUIRecyclerView2 = this.p;
            if (cOUIRecyclerView2 != null) {
                cOUIRecyclerView2.setVisibility(0);
            }
            FrameLayout frameLayout = this.n;
            if (frameLayout == null || frameLayout.getVisibility() != 8) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                ValueAnimator valueAnimator = this.y;
                if (!valueAnimator.isRunning()) {
                    valueAnimator.addListener(new c(this));
                    valueAnimator.reverse();
                }
            }
            q5a e2 = e();
            if (e2 == null || (j6 = e2.j6()) == null || !j6.L5()) {
                z3 = false;
            } else {
                z3 = true;
            }
            COUIToolbar cOUIToolbar = this.m;
            if (z3) {
                f(false, true);
                if (cOUIToolbar != null) {
                    cOUIToolbar.setTitle(R$string.picture_cast_change_device);
                    return;
                }
                return;
            }
            f(false, false);
            if (cOUIToolbar != null) {
                cOUIToolbar.setTitle(R$string.picture_cast_choose_device);
            }
        }
    }

    public final void i(a aVar) {
        boolean z;
        x5a j6;
        boolean z2;
        boolean z3;
        kg8.e("CastListDialog", "startSearch from=" + aVar, null);
        this.l = System.currentTimeMillis();
        j();
        this.e.clear();
        COUIToolbar cOUIToolbar = this.m;
        if (cOUIToolbar != null) {
            cOUIToolbar.setTitle(R$string.picture_cast_search_device);
        }
        COUICardView cOUICardView = this.o;
        boolean z4 = false;
        if (cOUICardView == null || cOUICardView.getVisibility() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            d dVar = new d(this);
            ValueAnimator valueAnimator = this.z;
            valueAnimator.addListener(dVar);
            valueAnimator.reverse();
        } else {
            COUIEmptyStateView cOUIEmptyStateView = this.q;
            if (cOUIEmptyStateView == null || cOUIEmptyStateView.getVisibility() != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            ValueAnimator valueAnimator2 = this.y;
            if (z2) {
                valueAnimator2.addListener(new e(this));
                valueAnimator2.reverse();
            } else {
                LinearLayout linearLayout = this.r;
                if (linearLayout == null || linearLayout.getVisibility() != 0) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3 && !valueAnimator2.isRunning()) {
                    valueAnimator2.addListener(new f(this));
                    valueAnimator2.start();
                }
            }
        }
        f(false, false);
        Handler handler = this.b;
        handler.postDelayed(new zy2(this, 2), 2000);
        h31 h31 = this.j;
        handler.removeCallbacks(h31);
        handler.postDelayed(h31, C.DEFAULT_SEEK_FORWARD_INCREMENT_MS);
        if (aVar != a.ON_RESUME) {
            z4 = true;
        }
        q5a e2 = e();
        if (e2 != null && (j6 = e2.j6()) != null) {
            j6.U5(this.h, z4);
        }
    }

    public final void j() {
        x5a j6;
        q5a e2 = e();
        if (e2 != null && (j6 = e2.j6()) != null) {
            j6.stopSearch();
        }
    }

    public final void k(String str) {
        Object obj;
        PhotoCastingDeviceListAdapter photoCastingDeviceListAdapter = this.k;
        if (photoCastingDeviceListAdapter != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(this.e);
            PhotoCastingDeviceListAdapter photoCastingDeviceListAdapter2 = this.k;
            if (photoCastingDeviceListAdapter2 != null) {
                Intrinsics.checkNotNullParameter(arrayList, "apply");
                DiffUtil.calculateDiff(new PhotoCastingDeviceListAdapter.a(photoCastingDeviceListAdapter2.c, arrayList), true).dispatchUpdatesTo(photoCastingDeviceListAdapter2);
            }
            Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
            int size = arrayList.size();
            photoCastingDeviceListAdapter.c = arrayList;
            kg8.e("CastListAdapter", cfi.a("setDataSet targetCount=", size, " targetCount=", size), null);
            if (photoCastingDeviceListAdapter.d != size) {
                photoCastingDeviceListAdapter.d = size;
                return;
            }
            try {
                Result.Companion companion = Result.Companion;
                photoCastingDeviceListAdapter.z(str);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r4 = Result.m102exceptionOrNullimpl(obj);
            if (r4 != null) {
                kg8.e("CastListAdapter", "setDataSet refreshViewHolders err=" + r4.getMessage(), null);
            }
        }
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, androidx.activity.ComponentDialog, android.app.Dialog
    @SuppressLint({"WrongConstant"})
    public final void onCreate(Bundle bundle) {
        x5a j6;
        View decorView;
        super.onCreate(bundle);
        kg8.e("CastListDialog", "onCreate", null);
        Window window = getWindow();
        if (!(window == null || (decorView = window.getDecorView()) == null)) {
            decorView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.oplus.aiunit.vision.yaf
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    boolean z;
                    PathInterpolator pathInterpolator = PhotoCastingDeviceListDialog.A;
                    PhotoCastingDeviceListDialog photoCastingDeviceListDialog = PhotoCastingDeviceListDialog.this;
                    Intrinsics.checkNotNullParameter(photoCastingDeviceListDialog, "this$0");
                    if (i4 != i8) {
                        boolean z2 = true;
                        if (photoCastingDeviceListDialog.getContext().getResources().getConfiguration().orientation == 1) {
                            COUICardView cOUICardView = photoCastingDeviceListDialog.o;
                            if (cOUICardView == null || cOUICardView.getVisibility() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                photoCastingDeviceListDialog.setHeight(photoCastingDeviceListDialog.getContext().getResources().getDimensionPixelSize(R$dimen.cast_list_dialog_height_default));
                            } else {
                                photoCastingDeviceListDialog.setHeight(photoCastingDeviceListDialog.getDialogHeight());
                            }
                        }
                        COUIButton cOUIButton = photoCastingDeviceListDialog.u;
                        if (cOUIButton == null || cOUIButton.getVisibility() != 0) {
                            z2 = false;
                        }
                        if (z2 && cOUIButton != null) {
                            ViewGroup.LayoutParams layoutParams = cOUIButton.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.width = photoCastingDeviceListDialog.getContext().getResources().getDimensionPixelSize(R$dimen.cast_list_dialog_button_width_large);
                            } else {
                                layoutParams = null;
                            }
                            cOUIButton.setLayoutParams(layoutParams);
                        }
                    }
                }
            });
        }
        this.n = (FrameLayout) findViewById(R$id.cast_list_dialog_no_content_root);
        this.o = (COUICardView) findViewById(R$id.cast_list_dialog_device_content);
        this.p = (COUIRecyclerView) findViewById(R$id.cast_list_dialog_listview);
        this.q = (COUIEmptyStateView) findViewById(R$id.cast_list_dialog_no_device);
        this.r = (LinearLayout) findViewById(R$id.cast_list_dialog_search_device);
        this.s = (EffectiveAnimationView) findViewById(R$id.cast_list_dialog_anim_search);
        boolean isNightMode = COUIDarkModeUtil.isNightMode(getContext());
        Lazy lazy = this.x;
        if (isNightMode) {
            if (((Boolean) lazy.getValue()).booleanValue()) {
                EffectiveAnimationView effectiveAnimationView = this.s;
                if (effectiveAnimationView != null) {
                    effectiveAnimationView.setAnimation(R$raw.cast_view_tablet_searching_dark);
                }
            } else {
                EffectiveAnimationView effectiveAnimationView2 = this.s;
                if (effectiveAnimationView2 != null) {
                    effectiveAnimationView2.setAnimation(R$raw.cast_view_phone_searching_dark);
                }
            }
        } else if (((Boolean) lazy.getValue()).booleanValue()) {
            EffectiveAnimationView effectiveAnimationView3 = this.s;
            if (effectiveAnimationView3 != null) {
                effectiveAnimationView3.setAnimation(R$raw.cast_view_tablet_searching);
            }
        } else {
            EffectiveAnimationView effectiveAnimationView4 = this.s;
            if (effectiveAnimationView4 != null) {
                effectiveAnimationView4.setAnimation(R$raw.cast_view_phone_searching);
            }
        }
        EffectiveAnimationView effectiveAnimationView5 = this.s;
        if (effectiveAnimationView5 != null) {
            effectiveAnimationView5.setRepeatCount(-1);
        }
        EffectiveAnimationView effectiveAnimationView6 = this.s;
        if (effectiveAnimationView6 != null) {
            effectiveAnimationView6.setRepeatMode(1);
        }
        COUIRecyclerView cOUIRecyclerView = this.p;
        if (cOUIRecyclerView != null) {
            cOUIRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        q5a e2 = e();
        if (!(e2 == null || (j6 = e2.j6()) == null)) {
            j6.v3(this.i);
        }
        setPanelBackgroundTintColor(COUIContextUtil.getAttrColor(getContext(), com.support.appcompat.R$attr.couiColorSurfaceWithCard));
        i(a.ON_CREATE);
    }

    @Override // com.coui.appcompat.panel.COUIBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        th = null;
        kg8.e("CastListDialog", "onDetachedFromWindow", th);
        j();
        q5a e2 = e();
        if (e2 != null) {
            try {
                x5a j6 = e2.j6();
                if (j6 != null) {
                    j6.l5(this.i);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                try {
                    throw th;
                } finally {
                    AutoCloseableKt.closeFinally(e2, th);
                }
            }
        }
        nt ntVar = nt.f7752a;
        nt.d(this.g);
        ValueAnimator valueAnimator = this.y;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
            valueAnimator.removeAllListeners();
        }
        ValueAnimator valueAnimator2 = this.z;
        if (valueAnimator2.isRunning()) {
            valueAnimator2.cancel();
            valueAnimator2.removeAllListeners();
        }
    }
}
