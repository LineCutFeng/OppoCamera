package com.oplus.gallery.pictureeditorpage.wallpaper;

import android.app.WallpaperManager;
import android.content.ContentUris;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import com.baidu.platform.comapi.map.MapController;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c1k;
import com.oplus.aiunit.vision.dsa;
import com.oplus.aiunit.vision.e1k;
import com.oplus.aiunit.vision.ecb;
import com.oplus.aiunit.vision.ew4;
import com.oplus.aiunit.vision.fcb;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.fy4;
import com.oplus.aiunit.vision.g1k;
import com.oplus.aiunit.vision.gcb;
import com.oplus.aiunit.vision.h1k;
import com.oplus.aiunit.vision.hma;
import com.oplus.aiunit.vision.hnc;
import com.oplus.aiunit.vision.i1k;
import com.oplus.aiunit.vision.i6a;
import com.oplus.aiunit.vision.i7n;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.j1k;
import com.oplus.aiunit.vision.j45;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kim;
import com.oplus.aiunit.vision.kxa;
import com.oplus.aiunit.vision.l8h;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.md5;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.nje;
import com.oplus.aiunit.vision.ok2;
import com.oplus.aiunit.vision.p7b;
import com.oplus.aiunit.vision.plk;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r0m;
import com.oplus.aiunit.vision.r8j;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.uvb;
import com.oplus.aiunit.vision.vd8;
import com.oplus.aiunit.vision.vnb;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w6j;
import com.oplus.aiunit.vision.w85;
import com.oplus.aiunit.vision.w9n;
import com.oplus.aiunit.vision.wnn;
import com.oplus.aiunit.vision.y11;
import com.oplus.aiunit.vision.zya;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity;
import com.oplus.gallery.business_lib.model.data.base.MediaObject;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.R$dimen;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.widget.ScalableView;
import com.oplus.gallery.photoeditor.widget.WallpaperSetterLargeButton;
import com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import com.oplus.wallpaper.sdk.ImageProcess;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.concurrent.Future;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SetAsWallpaperActivity.kt */
@w6j
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001:\u0005\u0004\u0005\u0006\u0007\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/wallpaper/SetAsWallpaperActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BasePermissionsActivity;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "c", "d", "e", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nSetAsWallpaperActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetAsWallpaperActivity.kt\ncom/oplus/gallery/pictureeditorpage/wallpaper/SetAsWallpaperActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,773:1\n329#2,4:774\n1#3:778\n*S KotlinDebug\n*F\n+ 1 SetAsWallpaperActivity.kt\ncom/oplus/gallery/pictureeditorpage/wallpaper/SetAsWallpaperActivity\n*L\n272#1:774,4\n*E\n"})
/* loaded from: classes10.dex */
public final class SetAsWallpaperActivity extends BasePermissionsActivity {
    public static final /* synthetic */ int f0;
    public vnb T;
    public mtb U;
    public int V;
    public int W;
    public boolean X;
    public boolean Y;
    public Bitmap Z;
    public ByteArrayInputStream a0;
    public qlc c0;
    public Future<Bitmap> d0;
    public Future<Bitmap> e0;
    public final Lazy C = LazyKt.lazy(new f(this));
    public final Lazy D = LazyKt.lazy(new g(this));
    public final Lazy E = LazyKt.lazy(new o(this));
    public final Lazy F = LazyKt.lazy(new m(this));
    public final Lazy G = LazyKt.lazy(new n(this));
    public final Lazy H = LazyKt.lazy(new p(this));
    public final Lazy O = LazyKt.lazy(new j(this));
    public final Lazy P = LazyKt.lazy(new q(this));
    public final Lazy Q = LazyKt.lazy(new h(this));
    public final Lazy R = LazyKt.lazy(new r(this));
    public final Lazy S = LazyKt.lazy(new k(this));
    public int b0 = -1;

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public final class a implements r0m.b<Integer> {
        public a() {
            SetAsWallpaperActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.r0m.b
        public final Integer a(r0m.c cVar) {
            int i;
            SetAsWallpaperActivity setAsWallpaperActivity = SetAsWallpaperActivity.this;
            Bitmap bitmap = setAsWallpaperActivity.Z;
            int i2 = setAsWallpaperActivity.W;
            int i3 = setAsWallpaperActivity.V;
            qlc qlc = setAsWallpaperActivity.c0;
            RectF rectF = new RectF(0.25f, 0.25f, 0.75f, 0.75f);
            int height = bitmap.getHeight();
            int max = Math.max(qlc.R(), 1);
            float max2 = (float) Math.max(qlc.y(), 1);
            float f = ((float) height) / max2;
            float f2 = (float) max;
            float f3 = (((float) i2) * 2.0f) / ((float) i3);
            if (f2 / max2 >= f3) {
                float f4 = ((f3 * max2) / f2) / 2.0f;
                rectF.set(0.5f - f4, 0.0f, f4 + 0.5f, 1.0f);
            } else {
                float f5 = ((f2 / f3) / max2) / 2.0f;
                rectF.set(0.0f, 0.5f - f5, 1.0f, f5 + 0.5f);
            }
            RectF rectF2 = new RectF(rectF.left * f2, rectF.top * max2, rectF.right * f2, rectF.bottom * max2);
            RectF rectF3 = new RectF(rectF2.left * f, rectF2.top * f, rectF2.right * f, rectF2.bottom * f);
            Rect rect = new Rect(Math.round(rectF3.left), Math.round(rectF3.top), Math.round(rectF3.right), Math.round(rectF3.bottom));
            if (rect.width() <= 0 || rect.height() <= 0) {
                i = -1;
            } else {
                int height2 = bitmap.getHeight();
                int width = bitmap.getWidth();
                if (height2 < rect.bottom) {
                    rect.bottom = height2;
                }
                if (width < rect.right) {
                    rect.right = width;
                }
                i = ImageProcess.a(bitmap, rect);
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    @SourceDebugExtension({"SMAP\nSetAsWallpaperActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetAsWallpaperActivity.kt\ncom/oplus/gallery/pictureeditorpage/wallpaper/SetAsWallpaperActivity$DecodeTask\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,773:1\n1#2:774\n*E\n"})
    /* loaded from: classes10.dex */
    public final class b implements r0m.b<Bitmap> {
        public b() {
            SetAsWallpaperActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.r0m.b
        public final Bitmap a(r0m.c cVar) {
            Object obj;
            Bitmap bitmap;
            SetAsWallpaperActivity setAsWallpaperActivity = SetAsWallpaperActivity.this;
            Bitmap bitmap2 = null;
            try {
                Result.Companion companion = Result.Companion;
                if (setAsWallpaperActivity.c0 == null) {
                    SetAsWallpaperActivity.r0(setAsWallpaperActivity);
                    Unit unit = Unit.INSTANCE;
                }
                qlc qlc = setAsWallpaperActivity.c0;
                if (qlc != null) {
                    bitmap = w52.C(w85.e(16777216, qlc.w()), qlc.K(), true);
                } else {
                    bitmap = null;
                }
                obj = Result.m99constructorimpl(bitmap);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.o("SetAsWallpaperActivity", "DecodeTask", r0);
            }
            if (!Result.m105isFailureimpl(obj)) {
                bitmap2 = obj;
            }
            return bitmap2;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public final class c implements ecb<Bitmap> {

        /* renamed from: a */
        public final qlc f15329a;
        public final /* synthetic */ SetAsWallpaperActivity b;

        public c(SetAsWallpaperActivity setAsWallpaperActivity, qlc qlc) {
            Intrinsics.checkNotNullParameter(qlc, MapController.ITEM_LAYER_TAG);
            this.b = setAsWallpaperActivity;
            this.f15329a = qlc;
        }

        @Override // com.oplus.aiunit.vision.ecb
        public final Bitmap e(fcb fcb) {
            dsa dsa;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            iwh O = this.b.O();
            rxi rxi = new rxi(5, 0, 0, null, null, null, 62);
            qlc qlc = this.f15329a;
            ecb b = kxa.b(O, qlc, rxi, 1);
            Bitmap bitmap = null;
            if (b != null) {
                dsa = (dsa) b.e(gcb.f4527a);
            } else {
                dsa = null;
            }
            if (dsa != null) {
                bitmap = dsa.f;
            }
            return w52.C(bitmap, qlc.K(), true);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    @SourceDebugExtension({"SMAP\nSetAsWallpaperActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SetAsWallpaperActivity.kt\ncom/oplus/gallery/pictureeditorpage/wallpaper/SetAsWallpaperActivity$ThumbNailJob\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,773:1\n1#2:774\n*E\n"})
    /* loaded from: classes10.dex */
    public final class d implements ecb<Bitmap> {
        public d() {
            SetAsWallpaperActivity.this = r1;
        }

        @Override // com.oplus.aiunit.vision.ecb
        public final Bitmap e(fcb fcb) {
            dsa dsa;
            Intrinsics.checkNotNullParameter(fcb, "jc");
            SetAsWallpaperActivity setAsWallpaperActivity = SetAsWallpaperActivity.this;
            if (setAsWallpaperActivity.c0 == null) {
                SetAsWallpaperActivity.r0(setAsWallpaperActivity);
                Unit unit = Unit.INSTANCE;
            }
            qlc qlc = setAsWallpaperActivity.c0;
            Bitmap bitmap = null;
            if (qlc != null) {
                ecb b = kxa.b(setAsWallpaperActivity.O(), qlc, new rxi(m6m.b(), 0, 0, null, null, null, 62), 1);
                if (b != null) {
                    dsa = (dsa) b.e(gcb.f4527a);
                } else {
                    dsa = null;
                }
                if (dsa != null) {
                    bitmap = dsa.f;
                }
                return w52.C(bitmap, qlc.K(), true);
            }
            kg8.e("SetAsWallpaperActivity", "ThumbNailJob call, get bitmap fail : mediaItem is null, return null", null);
            Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(setAsWallpaperActivity), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new a(null), 2, null);
            return null;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public final class e implements r0m.b<Boolean> {

        /* renamed from: a */
        public final int f15331a;

        public e(int i) {
            SetAsWallpaperActivity.this = r1;
            this.f15331a = i;
        }

        @Override // com.oplus.aiunit.vision.r0m.b
        public final Boolean a(r0m.c cVar) {
            boolean z;
            Object obj;
            Intrinsics.checkNotNullParameter(cVar, "jc");
            int i = SetAsWallpaperActivity.f0;
            SetAsWallpaperActivity setAsWallpaperActivity = SetAsWallpaperActivity.this;
            ScalableView A0 = setAsWallpaperActivity.A0();
            int i2 = this.f15331a;
            if (i2 == 2) {
                z = true;
            } else {
                z = false;
            }
            Throwable th = null;
            try {
                Result.Companion companion = Result.Companion;
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                Matrix wallpaperMatrix = A0.getWallpaperMatrix();
                kg8.e("SetAsWallpaperActivity", "getWallpaperInputStream: " + wallpaperMatrix + ", both: " + z + ", roll: " + setAsWallpaperActivity.Y + ", screenWidth: " + setAsWallpaperActivity.W + ", screeWidth: " + setAsWallpaperActivity.V, th);
                Bitmap bitmap = setAsWallpaperActivity.Z;
                if (bitmap != null) {
                    if (bitmap.isRecycled()) {
                        kg8.e("SetAsWallpaperActivity", "getWallpaperInputStream, wallpaperBitmap is recycled", th);
                    } else {
                        float f = 1.0f;
                        if (z) {
                            Drawable drawable = A0.getDrawable();
                            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
                            Bitmap a2 = fy4.a(drawable, wallpaperMatrix, setAsWallpaperActivity.W, setAsWallpaperActivity.V, 1.0f);
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            a2.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream2);
                            setAsWallpaperActivity.a0 = new ByteArrayInputStream(byteArrayOutputStream2.toByteArray());
                            a2.recycle();
                        }
                        Drawable drawable2 = A0.getDrawable();
                        Intrinsics.checkNotNullExpressionValue(drawable2, "getDrawable(...)");
                        Matrix wallpaperMatrix2 = A0.getWallpaperMatrix();
                        int i3 = setAsWallpaperActivity.W;
                        int i4 = setAsWallpaperActivity.V;
                        if (setAsWallpaperActivity.Y) {
                            f = 2.0f;
                        }
                        Bitmap a3 = fy4.a(drawable2, wallpaperMatrix2, i3, i4, f);
                        a3.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                        a3.recycle();
                    }
                }
                obj = Result.m99constructorimpl(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th2));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                kg8.o("SetAsWallpaperActivity", "getWallpaperInputStream: ", r1);
            }
            boolean r12 = Result.m105isFailureimpl(obj);
            Object obj2 = obj;
            if (r12) {
                obj2 = th;
            }
            ByteArrayInputStream byteArrayInputStream = (ByteArrayInputStream) obj2;
            try {
                return Boolean.valueOf(SetAsWallpaperActivity.t0(setAsWallpaperActivity, i2, byteArrayInputStream));
            } finally {
                try {
                    throw th;
                } finally {
                }
            }
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<ImageView> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        public static final void invoke$lambda$1$lambda$0(SetAsWallpaperActivity setAsWallpaperActivity, View view) {
            Intrinsics.checkNotNullParameter(setAsWallpaperActivity, "this$0");
            setAsWallpaperActivity.finish();
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            ImageView imageView = (ImageView) this.this$0.findViewById(R$id.back_icon);
            imageView.setOnClickListener(new plk(this.this$0, 2));
            return imageView;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            return (RelativeLayout) this.this$0.findViewById(R$id.set_wallpaper_layout);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<View> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.bottom_overlay);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class i extends zya {
        public final /* synthetic */ SetAsWallpaperActivity b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(setAsWallpaperActivity);
            this.b = setAsWallpaperActivity;
        }

        @Override // com.oplus.aiunit.vision.zya, com.oplus.aiunit.vision.hma
        public final void o(WindowInsetsCompat windowInsetsCompat) {
            Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
            super.o(windowInsetsCompat);
            SetAsWallpaperActivity setAsWallpaperActivity = this.b;
            setAsWallpaperActivity.t();
            setAsWallpaperActivity.y(0);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<i6a> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final i6a invoke() {
            View findViewById = this.this$0.findViewById(R$id.layout_lock_pre);
            if (findViewById instanceof i6a) {
                return (i6a) findViewById;
            }
            return null;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<a> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* compiled from: SetAsWallpaperActivity.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Handler {

            /* renamed from: a */
            public final /* synthetic */ SetAsWallpaperActivity f15332a;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(SetAsWallpaperActivity setAsWallpaperActivity, Looper looper) {
                super(looper);
                this.f15332a = setAsWallpaperActivity;
            }

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                mtb mtb;
                Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
                Bitmap bitmap = null;
                if (bi8.f2380a) {
                    kg8.e("SetAsWallpaperActivity", "handleMessage: what: " + message.what + ", obj: " + message.obj, null);
                }
                int i = message.what;
                boolean z = true;
                boolean z2 = false;
                SetAsWallpaperActivity setAsWallpaperActivity = this.f15332a;
                switch (i) {
                    case 0:
                        int i2 = SetAsWallpaperActivity.f0;
                        setAsWallpaperActivity.x0().removeMessages(0);
                        i6a i6a = (i6a) setAsWallpaperActivity.O.getValue();
                        if (i6a != null) {
                            i6a.a();
                        }
                        setAsWallpaperActivity.x0().sendEmptyMessageDelayed(0, SDKConfig.CWR_TIME);
                        return;
                    case 1:
                        if (setAsWallpaperActivity.Z != null) {
                            SetAsWallpaperActivity.u0(setAsWallpaperActivity);
                            return;
                        } else {
                            SetAsWallpaperActivity.s0(setAsWallpaperActivity);
                            return;
                        }
                    case 2:
                        mtb mtb2 = setAsWallpaperActivity.U;
                        if (mtb2 == null || !mtb2.f()) {
                            z = false;
                        }
                        if (z && (mtb = setAsWallpaperActivity.U) != null) {
                            mtb.b();
                        }
                        setAsWallpaperActivity.finish();
                        return;
                    case 3:
                        int i3 = SetAsWallpaperActivity.f0;
                        setAsWallpaperActivity.getClass();
                        kim.c(R$string.picture_lockscreen_apply_unsupported);
                        return;
                    case 4:
                        int i4 = SetAsWallpaperActivity.f0;
                        setAsWallpaperActivity.A0().onGlobalLayout();
                        return;
                    case 5:
                        Object obj = message.obj;
                        if (obj instanceof Bitmap) {
                            bitmap = (Bitmap) obj;
                        }
                        setAsWallpaperActivity.Z = bitmap;
                        SetAsWallpaperActivity.u0(setAsWallpaperActivity);
                        qlc qlc = setAsWallpaperActivity.c0;
                        if (qlc != null) {
                            if ((qlc.h() & 64) == 0) {
                                z = false;
                            }
                            z2 = z;
                        }
                        if (z2) {
                            ew4.d(LifecycleOwnerKt.getLifecycleScope(setAsWallpaperActivity), tfj.b(Dispatchers.INSTANCE), null, new b(), new e1k(setAsWallpaperActivity), 2);
                            return;
                        } else {
                            SetAsWallpaperActivity.s0(setAsWallpaperActivity);
                            return;
                        }
                    case 6:
                        Object obj2 = message.obj;
                        if (obj2 instanceof Bitmap) {
                            bitmap = (Bitmap) obj2;
                        }
                        setAsWallpaperActivity.Z = bitmap;
                        SetAsWallpaperActivity.u0(setAsWallpaperActivity);
                        return;
                    default:
                        kg8.e("SetAsWallpaperActivity", "initMainHandler, default", null);
                        return;
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0, this.this$0.getMainLooper());
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(1);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            vnb vnb = this.this$0.T;
            if (vnb != null) {
                vnb.m();
            }
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<ImageView> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
            int i = SetAsWallpaperActivity.f0;
            return (ImageView) setAsWallpaperActivity.z0().findViewById(R$id.iv_select);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<TextView> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
            int i = SetAsWallpaperActivity.f0;
            return (TextView) setAsWallpaperActivity.z0().findViewById(R$id.tv_scroll);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        public static final void invoke$lambda$1$lambda$0(SetAsWallpaperActivity setAsWallpaperActivity, View view) {
            Intrinsics.checkNotNullParameter(setAsWallpaperActivity, "this$0");
            int i = SetAsWallpaperActivity.f0;
            setAsWallpaperActivity.Y = !setAsWallpaperActivity.y0().isSelected();
            setAsWallpaperActivity.y0().setSelected(setAsWallpaperActivity.Y);
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
            int i = SetAsWallpaperActivity.f0;
            RelativeLayout relativeLayout = (RelativeLayout) setAsWallpaperActivity.w0().findViewById(R$id.select_layout);
            relativeLayout.setOnClickListener(new j1k(this.this$0, 0));
            return relativeLayout;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<WallpaperSetterLargeButton> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        public static final void invoke$lambda$1$lambda$0(SetAsWallpaperActivity setAsWallpaperActivity, View view) {
            boolean z;
            String[] strArr;
            Intrinsics.checkNotNullParameter(setAsWallpaperActivity, "this$0");
            vnb vnb = setAsWallpaperActivity.T;
            boolean z2 = true;
            if (vnb == null || !vnb.f()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                boolean z3 = setAsWallpaperActivity.X;
                Resources resources = setAsWallpaperActivity.getResources();
                String string = resources.getString(R$string.picture_lockscreen_wallpaper_apply);
                String string2 = resources.getString(R$string.picture_homescreen_wallpaper_apply);
                String string3 = resources.getString(R$string.picture_homescreen_and_lockscreen_wallpaper);
                String string4 = resources.getString(R$string.picture_view_more_wallpapers);
                WallpaperManager wallpaperManager = (WallpaperManager) setAsWallpaperActivity.getSystemService("wallpaper");
                if (wallpaperManager.getWallpaperInfo() == null || wallpaperManager.getWallpaperId(2) >= 0) {
                    z2 = false;
                }
                if (z2) {
                    if (!wnn.b(setAsWallpaperActivity) || !z3) {
                        strArr = new String[]{string, string3};
                    } else {
                        strArr = new String[]{string, string3, string4};
                    }
                } else if (!wnn.b(setAsWallpaperActivity) || !z3) {
                    strArr = new String[]{string, string2, string3};
                } else {
                    strArr = new String[]{string, string2, string3, string4};
                }
                Intrinsics.checkNotNullExpressionValue(strArr, "getWallpaperItems(...)");
                vnb.a aVar = new vnb.a(setAsWallpaperActivity);
                aVar.f8573a.setItems((CharSequence[]) strArr, (DialogInterface.OnClickListener) new nje(setAsWallpaperActivity, 2));
                aVar.l(com.oplus.gallery.basebiz.R$string.common_cancel, new c1k());
                aVar.k(view);
                vnb vnb2 = (vnb) aVar.a();
                vnb2.k();
                setAsWallpaperActivity.T = vnb2;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final WallpaperSetterLargeButton invoke() {
            SetAsWallpaperActivity setAsWallpaperActivity = this.this$0;
            int i = SetAsWallpaperActivity.f0;
            WallpaperSetterLargeButton wallpaperSetterLargeButton = (WallpaperSetterLargeButton) setAsWallpaperActivity.w0().findViewById(R$id.btn_ok);
            wallpaperSetterLargeButton.setOnClickListener(new ok2(this.this$0, 2));
            return wallpaperSetterLargeButton;
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<View> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.top_overlay);
        }
    }

    /* compiled from: SetAsWallpaperActivity.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<ScalableView> {
        final /* synthetic */ SetAsWallpaperActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(SetAsWallpaperActivity setAsWallpaperActivity) {
            super(0);
            this.this$0 = setAsWallpaperActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ScalableView invoke() {
            return (ScalableView) this.this$0.findViewById(R$id.preview_scalable_view);
        }
    }

    public static final void r0(SetAsWallpaperActivity setAsWallpaperActivity) {
        String str;
        String str2;
        if (setAsWallpaperActivity.c0 == null) {
            kg8.F("SetAsWallpaperActivity", "getMediaItemFromIntentData");
            Uri c2 = p7b.c(setAsWallpaperActivity.getIntent());
            qlc qlc = null;
            if (c2 == null) {
                kg8.K("SetAsWallpaperActivity", "getMediaItemFromIntentData, uri is null!", null);
                return;
            }
            Intent intent = setAsWallpaperActivity.getIntent();
            if (intent != null) {
                str = intent.getType();
            } else {
                str = null;
            }
            fue c3 = j45.c(c2, str);
            if (Intrinsics.areEqual("com.android.providers.media.documents", c2.getAuthority())) {
                String documentId = DocumentsContract.getDocumentId(c2);
                Intrinsics.checkNotNull(documentId);
                List list = StringsKt__StringsKt.split$default(documentId, new String[]{EventType.EventAssociationExtra.JOINT}, false, 0, 6, (Object) null);
                String str3 = (String) list.get(0);
                if (Intrinsics.areEqual("image", str3)) {
                    try {
                        Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, Long.parseLong((String) list.get(1)));
                        Intrinsics.checkNotNullExpressionValue(withAppendedId, "withAppendedId(...)");
                        Intent intent2 = setAsWallpaperActivity.getIntent();
                        if (intent2 != null) {
                            str2 = intent2.getType();
                        } else {
                            str2 = null;
                        }
                        c3 = j45.c(withAppendedId, str2);
                    } catch (NumberFormatException e2) {
                        kg8.P("SetAsWallpaperActivity", e2, null, 4);
                    }
                }
                kg8.K("SetAsWallpaperActivity", "DocumentsContract get path:" + c3 + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + str3, null);
            }
            if (c3 == null) {
                kg8.K("SetAsWallpaperActivity", "cannot get path for: " + c2 + ", or no data given", null);
                return;
            }
            MediaObject g2 = j45.g(c3);
            if (g2 instanceof qlc) {
                qlc = (qlc) g2;
            }
            if (qlc instanceof uvb) {
                if (((uvb) qlc).j == null) {
                    qlc = fwb.i(c3, false, false);
                }
                if (qlc == null || qlc.w() == null) {
                    qlc = hnc.a(setAsWallpaperActivity, qlc, c2, c3);
                }
            } else if (qlc instanceof i7n) {
                ((i7n) qlc).b.i();
                MediaObject g3 = j45.g(c3);
                Intrinsics.checkNotNull(g3, "null cannot be cast to non-null type com.oplus.gallery.business_lib.model.data.base.item.MediaItem");
                qlc = (qlc) g3;
            }
            setAsWallpaperActivity.c0 = qlc;
        }
    }

    public static final void s0(SetAsWallpaperActivity setAsWallpaperActivity) {
        Unit unit;
        setAsWallpaperActivity.getClass();
        kg8.F("SetAsWallpaperActivity", "loadOriginalBitmap");
        qlc qlc = setAsWallpaperActivity.c0;
        if (qlc != null) {
            setAsWallpaperActivity.e0 = setAsWallpaperActivity.O().i(new c(setAsWallpaperActivity, qlc), new i1k(setAsWallpaperActivity));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.e("SetAsWallpaperActivity", "loadThumbNail, mediaItem is null", null);
        }
    }

    public static final boolean t0(SetAsWallpaperActivity setAsWallpaperActivity, int i2, ByteArrayInputStream byteArrayInputStream) {
        boolean z;
        boolean z2;
        setAsWallpaperActivity.getClass();
        StringBuilder sb = new StringBuilder("setWallpaper: which: ");
        sb.append(i2);
        sb.append(", input: ");
        if (byteArrayInputStream != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", inputForLock: ");
        if (setAsWallpaperActivity.a0 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        kg8.e("SetAsWallpaperActivity", sb.toString(), null);
        WallpaperManager instance = WallpaperManager.getInstance(setAsWallpaperActivity.getApplicationContext());
        if (i2 != 0) {
            if (i2 == 1) {
                Intrinsics.checkNotNull(instance);
                synchronized (instance) {
                    if (byteArrayInputStream != null) {
                        instance.setStream(byteArrayInputStream, null, false, 1);
                    }
                    Unit unit = Unit.INSTANCE;
                }
                return true;
            } else if (i2 != 2) {
                return true;
            } else {
                setAsWallpaperActivity.v0();
                Intrinsics.checkNotNull(instance);
                synchronized (instance) {
                    if (byteArrayInputStream != null) {
                        instance.setStream(byteArrayInputStream, null, false, 1);
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                if (setAsWallpaperActivity.D0()) {
                    synchronized (instance) {
                        ByteArrayInputStream byteArrayInputStream2 = setAsWallpaperActivity.a0;
                        if (byteArrayInputStream2 != null) {
                            instance.setStream(byteArrayInputStream2, null, false, 2);
                        }
                    }
                    return true;
                }
                setAsWallpaperActivity.x0().sendEmptyMessage(3);
            }
        } else if (setAsWallpaperActivity.D0()) {
            setAsWallpaperActivity.v0();
            Intrinsics.checkNotNull(instance);
            synchronized (instance) {
                if (byteArrayInputStream != null) {
                    instance.setStream(byteArrayInputStream, null, false, 2);
                }
                Unit unit3 = Unit.INSTANCE;
            }
            return true;
        } else {
            setAsWallpaperActivity.x0().sendEmptyMessage(3);
        }
        return false;
    }

    public static final void u0(SetAsWallpaperActivity setAsWallpaperActivity) {
        Unit unit;
        boolean z;
        int i2;
        boolean z2;
        boolean z3;
        boolean z4;
        Bitmap bitmap = setAsWallpaperActivity.Z;
        if (bitmap != null) {
            setAsWallpaperActivity.A0().setImageBitmap(bitmap);
            bitmap.getHeight();
            bitmap.getWidth();
            RelativeLayout z0 = setAsWallpaperActivity.z0();
            Bitmap bitmap2 = setAsWallpaperActivity.Z;
            if (bitmap2 == null || (bitmap2.getWidth() * setAsWallpaperActivity.V) / bitmap2.getHeight() < setAsWallpaperActivity.W * 2 || bitmap2.getWidth() <= bitmap2.getHeight()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            z0.setVisibility(i2);
            DisplayMetrics displayMetrics = setAsWallpaperActivity.getResources().getDisplayMetrics();
            int bitmapBrightnessValue = ImageProcess.getBitmapBrightnessValue(bitmap, 0, 0, Math.min(displayMetrics.widthPixels, bitmap.getWidth()), Math.min(displayMetrics.heightPixels, bitmap.getHeight()));
            StringBuilder a2 = be8.a("isWallpaperBright = ", bitmapBrightnessValue, ": ");
            if (bitmapBrightnessValue >= 196) {
                z2 = true;
            } else {
                z2 = false;
            }
            k3c.a(a2, z2, "WallpaperSetUtil", null);
            if (bitmapBrightnessValue >= 196) {
                z3 = true;
            } else {
                z3 = false;
            }
            setAsWallpaperActivity.I(z3);
            ew4.d(LifecycleOwnerKt.getLifecycleScope(setAsWallpaperActivity), tfj.b(Dispatchers.INSTANCE), null, new a(), new vd8() { // from class: com.oplus.aiunit.vision.d1k
                @Override // com.oplus.aiunit.vision.vd8
                public final void c(qd8 qd8) {
                    Integer num;
                    int i3 = SetAsWallpaperActivity.f0;
                    SetAsWallpaperActivity setAsWallpaperActivity2 = SetAsWallpaperActivity.this;
                    Intrinsics.checkNotNullParameter(setAsWallpaperActivity2, "this$0");
                    try {
                        Result.Companion companion = Result.Companion;
                        num = Result.m99constructorimpl((Integer) qd8.get());
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        num = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Integer valueOf = Integer.valueOf((int) ViewCompat.MEASURED_STATE_MASK);
                    if (Result.m105isFailureimpl(num)) {
                        num = valueOf;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(setAsWallpaperActivity2), Dispatchers.getMain(), null, new k1k(setAsWallpaperActivity2, (Integer) num, null), 2, null);
                }
            }, 2);
            int d2 = r8j.d(setAsWallpaperActivity, null, "show_adjust_toast_times", 0);
            if (d2 < 3) {
                z4 = true;
            } else {
                z4 = false;
            }
            int i3 = d2 + 1;
            if (i3 <= 3) {
                r8j.j(setAsWallpaperActivity, null, "show_adjust_toast_times", i3);
            }
            if (z4) {
                Toast toast = kim.f6341a;
                if (toast != null) {
                    toast.cancel();
                    kim.f6341a = null;
                }
                kim.g(R$string.picture_adjust_wallpaper_size);
            }
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            kg8.o("SetAsWallpaperActivity", "onResourceReady, initView bitmap is null", null);
            Toast.makeText(setAsWallpaperActivity, R$string.picture_create_wallpaper_fail_to_load_image, 0).show();
            setAsWallpaperActivity.finish();
        }
    }

    public final ScalableView A0() {
        Object value = this.R.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ScalableView) value;
    }

    public final void B0() {
        int[] b2 = md5.b();
        if (b2 != null) {
            this.V = Math.max(b2[0], b2[1]);
            this.W = Math.min(b2[0], b2[1]);
        }
    }

    public final void C0() {
        int i2;
        Object value = this.C.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ImageView imageView = (ImageView) value;
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        if (layoutParams != null) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            Resources resources = getResources();
            if (v()) {
                i2 = R$dimen.picture_back_icon_margin_top_at_floating_window;
            } else {
                i2 = R$dimen.picture_back_icon_margin_top;
            }
            layoutParams2.topMargin = resources.getDimensionPixelSize(i2);
            imageView.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
    }

    public final boolean D0() {
        String str;
        String[] strArr = (String[]) y11.i.f12355a.getValue();
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str = "";
                break;
            }
            str = Settings.System.getString(getContentResolver(), strArr[i2]);
            if (!TextUtils.isEmpty(str)) {
                break;
            }
            i2++;
        }
        if (TextUtils.isEmpty(str) || Intrinsics.areEqual("com.android.keyguard", str) || Intrinsics.areEqual("com.android.systemui", str)) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.aiunit.vision.obe
    public final void Y0(WindowInsetsCompat windowInsetsCompat) {
        Intrinsics.checkNotNullParameter(windowInsetsCompat, "windowInsets");
        w0().setTranslationY(-((float) G(false)));
        vnb vnb = this.T;
        if (vnb != null) {
            vnb.m();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final Context Z(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context Z = super.Z(context);
        Intrinsics.checkNotNullParameter(this, "activity");
        return Z;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.uikit.responsiveui.c
    public final void a(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "uiConfig");
        super.a(bVar);
        com.oplus.gallery.foundation.uikit.responsiveui.b.a(bVar, new l(this));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController.a
    public final hma i() {
        return new i(this);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        a0();
        finish();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Intrinsics.checkNotNullParameter(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        C0();
        B0();
        ScalableView A0 = A0();
        int i2 = this.W;
        int i3 = this.V;
        A0.i = i2;
        A0.j = i3;
        A0.k = 0;
        A0.l = 0;
        x0().sendEmptyMessageDelayed(4, 10);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.X = p7b.b("fromGallery", false, getIntent());
        p7b.c(getIntent());
        if (bq4.e("is_realme_brand", false, 6)) {
            setContentView(R$layout.picture_cropimage_realme);
        } else {
            setContentView(R$layout.picture_cropimage);
        }
        B0();
        C0();
        y0().setSelected(this.Y);
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((WallpaperSetterLargeButton) value).o.set((float) this.W, (float) this.V);
        A0().setClickCallback(new h1k(this));
        this.d0 = O().i(new d(), new g1k(this));
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0015, code lost:
        if (r0.f() == true) goto L_0x0019;
     */
    @Override // com.oplus.gallery.basebiz.uikit.activity.BasePermissionsActivity, com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onDestroy() {
        /*
            r4 = this;
            super.onDestroy()
            java.lang.String r0 = "SetAsWallpaperActivity"
            java.lang.String r1 = "onDestroy"
            r2 = 0
            com.oplus.aiunit.vision.kg8.e(r0, r1, r2)
            com.oplus.aiunit.vision.mtb r0 = r4.U
            r1 = 0
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.f()
            r3 = 1
            if (r0 != r3) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r3 = r1
        L_0x0019:
            if (r3 == 0) goto L_0x0022
            com.oplus.aiunit.vision.mtb r0 = r4.U
            if (r0 == 0) goto L_0x0022
            r0.b()
        L_0x0022:
            android.os.Handler r0 = r4.x0()
            r0.removeCallbacksAndMessages(r2)
            android.graphics.Bitmap r0 = r4.Z
            if (r0 == 0) goto L_0x0030
            r0.recycle()
        L_0x0030:
            java.util.concurrent.Future<android.graphics.Bitmap> r0 = r4.d0
            if (r0 == 0) goto L_0x003f
            boolean r3 = r0.isDone()
            if (r3 != 0) goto L_0x003f
            r0.cancel(r1)
            r4.d0 = r2
        L_0x003f:
            java.util.concurrent.Future<android.graphics.Bitmap> r0 = r4.e0
            if (r0 == 0) goto L_0x004e
            boolean r3 = r0.isDone()
            if (r3 != 0) goto L_0x004e
            r0.cancel(r1)
            r4.e0 = r2
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.wallpaper.SetAsWallpaperActivity.onDestroy():void");
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        x0().sendEmptyMessage(0);
    }

    public final void v0() {
        Settings.System.putInt(getContentResolver(), "KeyguardWallpaperTxtColor", this.b0);
        Context applicationContext = getApplicationContext();
        if (l8h.b == null) {
            l8h.b = new l8h(applicationContext);
        }
        l8h l8h = l8h.b;
        Settings.System.putInt(getContentResolver(), "pictorial switch", 0);
        String str = (String) y11.i.b.getValue();
        l8h.getClass();
        boolean equals = str.equals("b3Bwb19jdGFfdXBkYXRlX3BpY3RvcmlhbA==");
        Context context = l8h.f6659a;
        if (equals) {
            Settings.System.putInt(context.getContentResolver(), "b3Bwb19jdGFfdXBkYXRlX3BpY3RvcmlhbA==", 0);
        } else if (str.equals(w9n.a("b3Bwb19waWN0b3JpYWxfYXBwbHk="))) {
            Settings.System.putInt(context.getContentResolver(), w9n.a("b3Bwb19waWN0b3JpYWxfYXBwbHk="), 0);
        } else if (str.equals(w9n.a("b3Bwb19waWN0b3JpYWxfYXV0b19wbGF5"))) {
            Settings.System.putInt(context.getContentResolver(), w9n.a("b3Bwb19waWN0b3JpYWxfYXV0b19wbGF5"), 0);
        }
    }

    public final RelativeLayout w0() {
        Object value = this.D.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RelativeLayout) value;
    }

    public final Handler x0() {
        return (Handler) this.S.getValue();
    }

    public final ImageView y0() {
        Object value = this.F.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final RelativeLayout z0() {
        Object value = this.E.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RelativeLayout) value;
    }
}
