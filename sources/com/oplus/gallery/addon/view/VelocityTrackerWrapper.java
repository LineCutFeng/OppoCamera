package com.oplus.gallery.addon.view;

import com.oplus.aiunit.vision.q8j;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: VelocityTrackerWrapper.kt */
/* loaded from: classes6.dex */
public final class VelocityTrackerWrapper {

    /* renamed from: a  reason: collision with root package name */
    public static final VelocityTrackerWrapper f13305a = new VelocityTrackerWrapper();
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(d.INSTANCE);
    public static final Lazy d = LazyKt.lazy(c.INSTANCE);

    /* compiled from: VelocityTrackerWrapper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/addon/view/VelocityTrackerWrapper$VelocityTrackerStrategy;", "", "(Ljava/lang/String;I)V", "IMPULSE", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class VelocityTrackerStrategy extends Enum<VelocityTrackerStrategy> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ VelocityTrackerStrategy[] $VALUES;
        public static final VelocityTrackerStrategy IMPULSE = new VelocityTrackerStrategy("IMPULSE", 0);

        private static final /* synthetic */ VelocityTrackerStrategy[] $values() {
            return new VelocityTrackerStrategy[]{IMPULSE};
        }

        static {
            VelocityTrackerStrategy[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private VelocityTrackerStrategy(String str, int i) {
        }

        public static EnumEntries<VelocityTrackerStrategy> getEntries() {
            return $ENTRIES;
        }

        public static VelocityTrackerStrategy valueOf(String str) {
            return (VelocityTrackerStrategy) Enum.valueOf(VelocityTrackerStrategy.class, str);
        }

        public static VelocityTrackerStrategy[] values() {
            return (VelocityTrackerStrategy[]) $VALUES.clone();
        }
    }

    /* compiled from: VelocityTrackerWrapper.kt */
    /* loaded from: classes6.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13306a;

        static {
            int[] iArr = new int[VelocityTrackerStrategy.values().length];
            try {
                iArr[VelocityTrackerStrategy.IMPULSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f13306a = iArr;
        }
    }

    /* compiled from: VelocityTrackerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Class<?>> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Class<?> invoke() {
            Object obj;
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(Class.forName("com.oplus.wrapper.view.VelocityTracker"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                q8j.f("VelocityTrackerWrapper", "Get class failed with exception :" + r0, null);
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            return (Class) obj;
        }
    }

    /* compiled from: VelocityTrackerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class c extends Lambda implements Function0<Method> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Method invoke() {
            Object obj;
            Method method = null;
            try {
                Result.Companion companion = Result.Companion;
                VelocityTrackerWrapper.f13305a.getClass();
                Class cls = (Class) VelocityTrackerWrapper.b.getValue();
                obj = Result.m99constructorimpl(cls != null ? cls.getMethod("obtain", Integer.TYPE) : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("VelocityTrackerWrapper", " [obtain] failed with exception:" + r1, null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                method = obj;
            }
            return method;
        }
    }

    /* compiled from: VelocityTrackerWrapper.kt */
    /* loaded from: classes6.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Object obj;
            Field field;
            Integer num = null;
            try {
                Result.Companion companion = Result.Companion;
                VelocityTrackerWrapper.f13305a.getClass();
                Class cls = (Class) VelocityTrackerWrapper.b.getValue();
                Object obj2 = (cls == null || (field = cls.getField("VELOCITY_TRACKER_STRATEGY_IMPULSE")) == null) ? null : field.get(null);
                obj = Result.m99constructorimpl(obj2 instanceof Integer ? (Integer) obj2 : null);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj);
            if (r1 != null) {
                q8j.f("VelocityTrackerWrapper", "Get strategy FIELD_NAME_VELOCITY_TRACKER_STRATEGY_IMPULSE failed. exception:" + r1, null);
            }
            if (!Result.m105isFailureimpl(obj)) {
                num = obj;
            }
            return num;
        }
    }
}
