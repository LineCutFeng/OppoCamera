package com.oplus.gallery.concisephotopage.ui.section.masktips.activity;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.animation.COUIEaseInterpolator;
import com.oplus.aiunit.vision.dp4;
import com.oplus.aiunit.vision.ep4;
import com.oplus.aiunit.vision.fp4;
import com.oplus.aiunit.vision.ip4;
import com.oplus.aiunit.vision.jp4;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kp4;
import com.oplus.aiunit.vision.lp4;
import com.oplus.aiunit.vision.qol;
import com.oplus.aiunit.vision.yo4;
import com.oplus.anim.EffectiveAnimationView;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.concisephotopage.ui.section.masktips.activity.ConciseMaskTipsActivity;
import com.oplus.gallery.concisephotopage.ui.section.masktips.activity.a;
import com.oplus.gallery.foundation.ui.systembar.ActivitySystemBarController;
import com.oplus.gallery.foundation.ui.systembar.SystemBarController;
import com.oplus.gallery.photo_page.R$dimen;
import com.oplus.gallery.photo_page.R$id;
import com.oplus.gallery.photo_page.R$layout;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;

/* compiled from: ConciseMaskTipsActivity.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/concisephotopage/ui/section/masktips/activity/ConciseMaskTipsActivity;", "Lcom/oplus/gallery/basebiz/uikit/activity/BaseActivity;", "<init>", "()V", com.baidu.mapauto.auth.net.a.b, "b", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nConciseMaskTipsActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ConciseMaskTipsActivity.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/activity/ConciseMaskTipsActivity\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,363:1\n262#2,2:364\n262#2,2:366\n1#3:368\n*S KotlinDebug\n*F\n+ 1 ConciseMaskTipsActivity.kt\ncom/oplus/gallery/concisephotopage/ui/section/masktips/activity/ConciseMaskTipsActivity\n*L\n191#1:364,2\n218#1:366,2\n*E\n"})
/* loaded from: classes8.dex */
public final class ConciseMaskTipsActivity extends BaseActivity {
    public static final COUIEaseInterpolator R = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator S = new COUIEaseInterpolator();
    public static final COUIEaseInterpolator T = new COUIEaseInterpolator();
    public ImageView B;
    public ImageView C;
    public ImageView D;
    public TextView E;
    public EffectiveAnimationView F;
    public ObjectAnimator G;
    public Messenger H;
    public final String Q;
    public final Lazy A = LazyKt.lazy(new c(this));
    public final Handler O = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.oplus.aiunit.vision.xo4
        @Override // android.os.Handler.Callback
        public final boolean handleMessage(Message message) {
            COUIEaseInterpolator cOUIEaseInterpolator = ConciseMaskTipsActivity.R;
            ConciseMaskTipsActivity conciseMaskTipsActivity = ConciseMaskTipsActivity.this;
            conciseMaskTipsActivity.getClass();
            int i = message.what;
            String str = conciseMaskTipsActivity.Q;
            Bitmap bitmap = null;
            String str2 = null;
            if (i == 2) {
                Object obj = message.obj;
                if (obj instanceof Bitmap) {
                    bitmap = (Bitmap) obj;
                }
                kg8.i(str, new bp4(bitmap), 2);
                ImageView imageView = conciseMaskTipsActivity.B;
                if (imageView == null) {
                    return true;
                }
                imageView.setImageBitmap(bitmap);
                return true;
            } else if (i == 3) {
                Object obj2 = message.obj;
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                }
                kg8.i(str, new cp4(str2), 2);
                TextView textView = conciseMaskTipsActivity.E;
                if (textView == null) {
                    return true;
                }
                textView.setText(str2);
                return true;
            } else if (i != 4) {
                return true;
            } else {
                kg8.i(str, zo4.INSTANCE, 2);
                ap4 ap4 = new ap4(conciseMaskTipsActivity);
                if (!conciseMaskTipsActivity.P.isShowed()) {
                    kg8.i(str, gp4.INSTANCE, 2);
                    return true;
                }
                kg8.i(str, hp4.INSTANCE, 2);
                conciseMaskTipsActivity.P = ConciseMaskTipsActivity.b.HIDING;
                ImageView imageView2 = conciseMaskTipsActivity.C;
                if (imageView2 == null) {
                    return true;
                }
                imageView2.setAlpha(0.0f);
                imageView2.setVisibility(0);
                imageView2.animate().alpha(1.0f).setDuration(500).setInterpolator(ConciseMaskTipsActivity.S).setListener(new a(conciseMaskTipsActivity, ap4)).start();
                return true;
            }
        }
    });
    public b P = b.SHOWED;

    /* compiled from: ConciseMaskTipsActivity.kt */
    /* loaded from: classes8.dex */
    public final class a implements GestureDetector.OnGestureListener {

        /* renamed from: a  reason: collision with root package name */
        public float f13894a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            this.f13894a = 0.0f;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            if (f2 >= -5000.0f) {
                return false;
            }
            ConciseMaskTipsActivity conciseMaskTipsActivity = ConciseMaskTipsActivity.this;
            boolean isShowed = conciseMaskTipsActivity.P.isShowed();
            String str = conciseMaskTipsActivity.Q;
            if (!isShowed) {
                kg8.i(str, dp4.INSTANCE, 2);
                return true;
            }
            kg8.i(str, ep4.INSTANCE, 2);
            conciseMaskTipsActivity.i0(5, null);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            float f3 = this.f13894a + f2;
            this.f13894a = f3;
            if (f3 <= 200.0f) {
                return false;
            }
            ConciseMaskTipsActivity conciseMaskTipsActivity = ConciseMaskTipsActivity.this;
            boolean isShowed = conciseMaskTipsActivity.P.isShowed();
            String str = conciseMaskTipsActivity.Q;
            if (!isShowed) {
                kg8.i(str, dp4.INSTANCE, 2);
                return true;
            }
            kg8.i(str, ep4.INSTANCE, 2);
            conciseMaskTipsActivity.i0(5, null);
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, "e");
            COUIEaseInterpolator cOUIEaseInterpolator = ConciseMaskTipsActivity.R;
            ConciseMaskTipsActivity conciseMaskTipsActivity = ConciseMaskTipsActivity.this;
            conciseMaskTipsActivity.N0();
            conciseMaskTipsActivity.y(0);
            ActivitySystemBarController activitySystemBarController = conciseMaskTipsActivity.f13991a;
            SystemBarController.Impl impl = activitySystemBarController.f14016a.b;
            SystemBarController systemBarController = SystemBarController.this;
            qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
            Window window = systemBarController.f14020a;
            if (window != null) {
                window.setStatusBarColor(0);
                window.setStatusBarContrastEnforced(false);
            }
            activitySystemBarController.f14016a.a();
            conciseMaskTipsActivity.t();
            return true;
        }
    }

    /* compiled from: ConciseMaskTipsActivity.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    /* loaded from: classes8.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b SHOWED = new b("SHOWED", 0);
        public static final b HIDING = new b("HIDING", 1);
        public static final b HIDED = new b("HIDED", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{SHOWED, HIDING, HIDED};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private b(String str, int i) {
        }

        public static EnumEntries<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }

        public final boolean isShowed() {
            if (this == SHOWED) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: ConciseMaskTipsActivity.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ ConciseMaskTipsActivity this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(ConciseMaskTipsActivity conciseMaskTipsActivity) {
            super(0);
            this.this$0 = conciseMaskTipsActivity;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            ConciseMaskTipsActivity conciseMaskTipsActivity = this.this$0;
            return new GestureDetector(conciseMaskTipsActivity, new a());
        }
    }

    /* compiled from: ConciseMaskTipsActivity.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[sendMsgToRemoteHost] ignore, no remoteHostMessenger";
        }
    }

    public ConciseMaskTipsActivity() {
        StringBuilder sb = new StringBuilder("ConciseMaskTipsActivity(0x");
        String num = Integer.toString(hashCode(), CharsKt.checkRadix(16));
        Intrinsics.checkNotNullExpressionValue(num, "toString(...)");
        String upperCase = num.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        sb.append(upperCase);
        sb.append(')');
        this.Q = sb.toString();
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean U(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity
    public final boolean X(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public final void i0(int i, Object obj) {
        Messenger messenger = this.H;
        if (messenger == null) {
            kg8.i(this.Q, d.INSTANCE, 2);
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = i;
        obtain.obj = obj;
        messenger.send(obtain);
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, com.oplus.gallery.foundation.ui.BaseUiActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Messenger messenger;
        super.onCreate(bundle);
        N0();
        y(0);
        ActivitySystemBarController activitySystemBarController = this.f13991a;
        SystemBarController.Impl impl = activitySystemBarController.f14016a.b;
        SystemBarController systemBarController = SystemBarController.this;
        qol.a(impl, systemBarController.f14020a, "setStatusBarColor");
        Window window = systemBarController.f14020a;
        if (window != null) {
            window.setStatusBarColor(0);
            window.setStatusBarContrastEnforced(false);
        }
        activitySystemBarController.f14016a.a();
        t();
        setContentView(R$layout.concisephoto_activity_masktips);
        this.B = (ImageView) requireViewById(R$id.iv_photo_mask_bg);
        this.C = (ImageView) requireViewById(R$id.iv_photo_mask_fg);
        this.D = (ImageView) requireViewById(R$id.iv_photo_mask_tips_arrow);
        this.E = (TextView) requireViewById(R$id.tv_photo_mask_tips_text);
        this.F = (EffectiveAnimationView) requireViewById(R$id.eav_photo_mask_anim_breathing_bg);
        ImageView imageView = this.B;
        if (imageView != null) {
            imageView.setOnTouchListener(new View.OnTouchListener() { // from class: com.oplus.aiunit.vision.wo4
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    COUIEaseInterpolator cOUIEaseInterpolator = ConciseMaskTipsActivity.R;
                    ConciseMaskTipsActivity conciseMaskTipsActivity = ConciseMaskTipsActivity.this;
                    Intrinsics.checkNotNullParameter(conciseMaskTipsActivity, "this$0");
                    return ((GestureDetector) conciseMaskTipsActivity.A.getValue()).onTouchEvent(motionEvent);
                }
            });
        }
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            messenger = (Messenger) extras.getParcelable("remoteMessenger");
        } else {
            messenger = null;
        }
        this.H = messenger;
        Handler handler = this.O;
        kg8.i(this.Q, new yo4(new Messenger(handler), this), 2);
        i0(1, new Messenger(handler));
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onPause() {
        super.onPause();
        lp4 lp4 = lp4.INSTANCE;
        String str = this.Q;
        kg8.i(str, lp4, 2);
        ObjectAnimator objectAnimator = this.G;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.G = null;
        kg8.i(str, kp4.INSTANCE, 2);
        EffectiveAnimationView effectiveAnimationView = this.F;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.pauseAnimation();
        }
    }

    @Override // com.oplus.gallery.basebiz.uikit.activity.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        super.onResume();
        ImageView imageView = this.C;
        if (imageView != null) {
            imageView.setAlpha(1.0f);
            imageView.setVisibility(0);
            imageView.animate().alpha(0.0f).setDuration(500).setInterpolator(R).setListener(new jp4(imageView)).start();
        }
        ip4 ip4 = ip4.INSTANCE;
        String str = this.Q;
        kg8.i(str, ip4, 2);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.D, View.TRANSLATION_Y, 0.0f, -getResources().getDimension(R$dimen.photopage_masktips_img_arrow_anim_delta_y)).setDuration(1000L);
        duration.setRepeatMode(2);
        duration.setRepeatCount(-1);
        duration.setInterpolator(T);
        duration.start();
        this.G = duration;
        kg8.i(str, fp4.INSTANCE, 2);
        EffectiveAnimationView effectiveAnimationView = this.F;
        if (effectiveAnimationView != null) {
            effectiveAnimationView.playAnimation();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        i0(6, null);
        finish();
    }
}
