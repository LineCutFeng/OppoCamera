package com.oplus.gallery.addon.os;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.provider.Settings;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.heytap.addon.content.IOplusFeatureConfigList;
import com.oplus.aiunit.vision.nnb;
import com.oplus.aiunit.vision.pg2;
import com.oplus.aiunit.vision.q8j;
import com.oplus.content.OplusFeatureConfigManager;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: VibratorUtils.kt */
@SourceDebugExtension({"SMAP\nVibratorUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VibratorUtils.kt\ncom/oplus/gallery/addon/os/VibratorUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,283:1\n1#2:284\n*E\n"})
/* loaded from: classes6.dex */
public final class VibratorUtils {

    /* renamed from: a  reason: collision with root package name */
    public static long f13294a;
    public static HandlerThread b;
    public static c c;
    public static nnb d;
    public static Vibrator e;
    public static final Lazy f = LazyKt.lazy(d.INSTANCE);
    public static final Lazy g = LazyKt.lazy(e.INSTANCE);

    /* compiled from: VibratorUtils.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/addon/os/VibratorUtils$EffectType;", "", "(Ljava/lang/String;I)V", "VIBRATE_TYPE_WEAKEST", "VIBRATE_TYPE_WEAK", "VIBRATE_TYPE_MODERATE", "VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT", "VIBRATE_TYPE_CUSTOMIZED_WEAK", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class EffectType extends Enum<EffectType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ EffectType[] $VALUES;
        public static final EffectType VIBRATE_TYPE_WEAKEST = new EffectType("VIBRATE_TYPE_WEAKEST", 0);
        public static final EffectType VIBRATE_TYPE_WEAK = new EffectType("VIBRATE_TYPE_WEAK", 1);
        public static final EffectType VIBRATE_TYPE_MODERATE = new EffectType("VIBRATE_TYPE_MODERATE", 2);
        public static final EffectType VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT = new EffectType("VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT", 3);
        public static final EffectType VIBRATE_TYPE_CUSTOMIZED_WEAK = new EffectType("VIBRATE_TYPE_CUSTOMIZED_WEAK", 4);

        private static final /* synthetic */ EffectType[] $values() {
            return new EffectType[]{VIBRATE_TYPE_WEAKEST, VIBRATE_TYPE_WEAK, VIBRATE_TYPE_MODERATE, VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT, VIBRATE_TYPE_CUSTOMIZED_WEAK};
        }

        static {
            EffectType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private EffectType(String str, int i) {
        }

        public static EnumEntries<EffectType> getEntries() {
            return $ENTRIES;
        }

        public static EffectType valueOf(String str) {
            return (EffectType) Enum.valueOf(EffectType.class, str);
        }

        public static EffectType[] values() {
            return (EffectType[]) $VALUES.clone();
        }
    }

    /* compiled from: VibratorUtils.kt */
    /* loaded from: classes6.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13295a;
        public final EffectType b;

        public a() {
            this(0);
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f13295a == (aVar = (a) obj).f13295a && this.b == aVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (Boolean.hashCode(this.f13295a) * 31);
        }

        public final String toString() {
            return "VibrateData(slidingScene=" + this.f13295a + ", vibrateType=" + this.b + ')';
        }

        public a(boolean z, EffectType effectType) {
            Intrinsics.checkNotNullParameter(effectType, "vibrateType");
            this.f13295a = z;
            this.b = effectType;
        }

        public /* synthetic */ a(int i) {
            this(false, EffectType.VIBRATE_TYPE_WEAKEST);
        }
    }

    /* compiled from: VibratorUtils.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13296a;

        static {
            int[] iArr = new int[EffectType.values().length];
            try {
                iArr[EffectType.VIBRATE_TYPE_CUSTOMIZED_WEAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EffectType.VIBRATE_TYPE_MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EffectType.VIBRATE_TYPE_WEAK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EffectType.VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EffectType.VIBRATE_TYPE_WEAKEST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f13296a = iArr;
        }
    }

    /* compiled from: VibratorUtils.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Handler {

        /* renamed from: a  reason: collision with root package name */
        public long f13297a;
        public final Context b;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Looper looper, Context context, EffectType effectType) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(effectType, "vibrateType");
            this.b = context.getApplicationContext();
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            a aVar;
            Intrinsics.checkNotNullParameter(message, NotificationCompat.CATEGORY_MESSAGE);
            Object obj = message.obj;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar == null) {
                q8j.e("VibratorUtils", "[handleMessage] msg.obj is not VibrateData");
                aVar = new a(0);
            }
            boolean e = pg2.e();
            Context context = this.b;
            EffectType effectType = aVar.b;
            boolean z = aVar.f13295a;
            if (e) {
                Intrinsics.checkNotNullExpressionValue(context, "appContext");
                VibratorUtils.d(context, effectType, z);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.f13297a > 100) {
                Intrinsics.checkNotNullExpressionValue(context, "appContext");
                VibratorUtils.d(context, effectType, z);
                this.f13297a = currentTimeMillis;
            }
        }
    }

    /* compiled from: VibratorUtils.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<Boolean> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature(IOplusFeatureConfigList.FEATURE_LMVIBRATOR_SUPPORT)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("VibratorUtils", "OplusFeatureConfigManager.getInstance with exception " + r0.getMessage(), null);
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }

    /* compiled from: VibratorUtils.kt */
    /* loaded from: classes6.dex */
    public static final class e extends Lambda implements Function0<Boolean> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Object obj;
            HandlerThread handlerThread = VibratorUtils.b;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Boolean.valueOf(OplusFeatureConfigManager.getInstance().hasFeature("oplus.software.vibrator_luxunvibrator")));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("VibratorUtils", "OplusFeatureConfigManager.getInstance hasFeature with exception " + r0.getMessage(), null);
            }
            obj = Boolean.FALSE;
            if (Result.m105isFailureimpl(obj)) {
            }
            return (Boolean) obj;
        }
    }

    @JvmStatic
    public static final boolean a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Settings.System.getInt(new ContextWrapper(context).getContentResolver(), "haptic_feedback_enabled", 1) != 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void b(@NonNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!a(context)) {
            q8j.e("VibratorUtils", "the current device does not enable vibration");
        } else if (((Boolean) g.getValue()).booleanValue()) {
            f(context, EffectType.VIBRATE_TYPE_CUSTOMIZED_SPREAD_OUT);
        } else {
            q8j.e("VibratorUtils", "the current device does not has lu xun feature");
        }
    }

    @JvmStatic
    public static final void c() {
        HandlerThread handlerThread = b;
        if (handlerThread != null) {
            Looper looper = handlerThread.getLooper();
            if (looper != null) {
                looper.quit();
            }
            c cVar = c;
            if (cVar != null) {
                cVar.removeMessages(100);
            }
            b = null;
            c = null;
        }
    }

    @Deprecated(message = "使用vibrateInSubThread，OS16.0搞掉")
    @JvmStatic
    @JvmOverloads
    public static final void d(@NonNull Context context, EffectType effectType, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectType, "type");
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext);
        Vibrator vibrator = null;
        if (!a(applicationContext)) {
            q8j.f("VibratorUtils", "the current device does not enable vibration", null);
        } else if (((Boolean) f.getValue()).booleanValue()) {
            f(applicationContext, effectType);
        } else if (!z) {
            if (e == null) {
                Object systemService = applicationContext.getSystemService("vibrator");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.Vibrator");
                e = (Vibrator) systemService;
            }
            VibrationEffect createOneShot = VibrationEffect.createOneShot(50, -1);
            Vibrator vibrator2 = e;
            if (vibrator2 != null) {
                if (vibrator2.hasVibrator()) {
                    vibrator = vibrator2;
                }
                if (vibrator != null) {
                    vibrator.vibrate(createOneShot);
                }
            }
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final void e(Context context, EffectType effectType, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectType, "vibrateType");
        if (b == null) {
            HandlerThread handlerThread = new HandlerThread("VIBRATE");
            b = handlerThread;
            handlerThread.start();
        }
        if (c == null) {
            HandlerThread handlerThread2 = b;
            Intrinsics.checkNotNull(handlerThread2);
            Looper looper = handlerThread2.getLooper();
            Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
            c = new c(looper, context, effectType);
        }
        c cVar = c;
        if (cVar != null) {
            cVar.removeMessages(100);
        }
        Message obtain = Message.obtain();
        obtain.what = 100;
        obtain.obj = new a(z, effectType);
        c cVar2 = c;
        if (cVar2 != null) {
            cVar2.sendMessage(obtain);
        }
    }

    @JvmStatic
    @SuppressLint({"WrongConstant"})
    public static final void f(Context context, EffectType effectType) {
        if (d == null) {
            d = new nnb(context);
        }
        nnb nnb = d;
        if (nnb != null) {
            int i = b.f13296a[effectType.ordinal()];
            int i2 = 1;
            if (i == 1) {
                i2 = 68;
            } else if (i == 2) {
                i2 = 2;
            } else if (i != 3) {
                if (i == 4) {
                    i2 = 50;
                } else if (i == 5) {
                    i2 = 0;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            }
            nnb.b(i2);
        }
    }
}
