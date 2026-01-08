package com.oplus.aiunit.vision;

import android.content.Context;
import android.hardware.display.DisplayManager;
import android.view.Display;
import com.oplus.gallery.framework.abilities.hardware.IDisplay;
import com.oplus.gallery.photo_page.viewmodel.reactivefold.PhotoReactiveFoldViewModel;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: HardwareDisplayImpl.kt */
@SourceDebugExtension({"SMAP\nHardwareDisplayImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HardwareDisplayImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/HardwareDisplayImpl\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,119:1\n13309#2:120\n13310#2:135\n1#3:121\n1#3:132\n1603#4,9:122\n1855#4:131\n1856#4:133\n1612#4:134\n*S KotlinDebug\n*F\n+ 1 HardwareDisplayImpl.kt\ncom/oplus/gallery/framework/abilities/hardware/display/HardwareDisplayImpl\n*L\n96#1:120\n96#1:135\n101#1:132\n101#1:122,9\n101#1:131\n101#1:133\n101#1:134\n*E\n"})
/* loaded from: classes9.dex */
public final class xn9 implements IDisplay {

    /* renamed from: a  reason: collision with root package name */
    public final Context f12198a;
    public final h7a b;
    public final /* synthetic */ vl5 c;
    public final Lazy d = LazyKt.lazy(new ao9(this));
    public final do9 e = new do9(this);
    public final Lazy f = LazyKt.lazy(new zn9(this));
    public final Lazy g = LazyKt.lazy(new fo9(this));
    public final Lazy h = LazyKt.lazy(new yn9(this));
    public final Lazy i = LazyKt.lazy(new eo9(this));

    /* compiled from: HardwareDisplayImpl.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12199a;

        static {
            int[] iArr = new int[IDisplay.DualDisplayStatus.values().length];
            try {
                iArr[IDisplay.DualDisplayStatus.DUAL_ON.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[IDisplay.DualDisplayStatus.SEC_ON.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12199a = iArr;
        }
    }

    /* compiled from: HardwareDisplayImpl.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ Throwable $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Throwable th) {
            super(0);
            this.$it = th;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[requestDualDisplayStatus] error=" + this.$it;
        }
    }

    public xn9(Context context, m7a m7a) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f12198a = context;
        this.b = m7a;
        this.c = new vl5(context, m7a);
    }

    public static final Float h(xn9 xn9, do9 do9, String... strArr) {
        boolean z;
        String str;
        List<String> list;
        xn9.getClass();
        int length = strArr.length;
        int i = 0;
        while (true) {
            Float f = null;
            if (i < length) {
                String str2 = strArr[i];
                String invoke = do9.invoke((do9) str2);
                if (invoke.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str = invoke;
                } else {
                    str = null;
                }
                if (!(str == null || (list = StringsKt__StringsKt.split$default(str, new String[]{","}, false, 0, 6, (Object) null)) == null)) {
                    ArrayList arrayList = new ArrayList();
                    for (String str3 : list) {
                        Float floatOrNull = StringsKt.toFloatOrNull(StringsKt.trim((CharSequence) str3).toString());
                        if (floatOrNull != null) {
                            arrayList.add(floatOrNull);
                        }
                    }
                    f = CollectionsKt___CollectionsKt.m539minOrNull((Iterable<Float>) arrayList);
                }
                kg8.i("HardwareDisplayImpl", new bo9(str2, invoke, f), 2);
                if (f != null) {
                    return Float.valueOf(f.floatValue());
                }
                i++;
            } else {
                kg8.P("HardwareDisplayImpl", null, new co9(strArr), 2);
                return null;
            }
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final void a(PhotoReactiveFoldViewModel.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "observer");
        vl5 vl5 = this.c;
        vl5.getClass();
        Intrinsics.checkNotNullParameter(hVar, "observer");
        ReentrantReadWriteLock.WriteLock writeLock = vl5.d.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        LinkedHashSet linkedHashSet = vl5.c;
        try {
            linkedHashSet.remove(hVar);
            if (!(!linkedHashSet.isEmpty()) && vl5.e.compareAndSet(true, false)) {
                Object value = vl5.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((DisplayManager) value).unregisterDisplayListener(vl5.f);
                kg8.i("DisplayFoldModeManagerImpl", bm5.INSTANCE, 2);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final Boolean b(IDisplay.DualDisplayStatus dualDisplayStatus) {
        Object obj;
        boolean z;
        int i;
        Intrinsics.checkNotNullParameter(dualDisplayStatus, "status");
        try {
            Result.Companion companion = Result.Companion;
            int i2 = a.f12199a[dualDisplayStatus.ordinal()];
            if (i2 == 1) {
                i = 99;
            } else if (i2 != 2) {
                i = -1;
            } else {
                i = 101;
            }
            obj = Result.m99constructorimpl(Boolean.valueOf(ut.a(i)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kg8.N("HardwareDisplayImpl", r3, new b(r3));
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        Boolean bool = (Boolean) obj;
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final void c(PhotoReactiveFoldViewModel.h hVar) {
        Intrinsics.checkNotNullParameter(hVar, "observer");
        vl5 vl5 = this.c;
        vl5.getClass();
        Intrinsics.checkNotNullParameter(hVar, "observer");
        ReentrantReadWriteLock.WriteLock writeLock = vl5.d.writeLock();
        Intrinsics.checkNotNullExpressionValue(writeLock, "writeLock(...)");
        writeLock.lock();
        try {
            vl5.c.add(hVar);
            if (vl5.e.compareAndSet(false, true)) {
                Object value = vl5.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                ((DisplayManager) value).registerDisplayListener(vl5.f, null);
                kg8.i("DisplayFoldModeManagerImpl", zl5.INSTANCE, 2);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            writeLock.unlock();
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final IDisplay.a d() {
        return this.c.a();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final Float e(Context context) {
        Float f;
        Intrinsics.checkNotNullParameter(context, "context");
        if (yt4.c(context)) {
            f = (Float) this.f.getValue();
        } else {
            f = (Float) this.g.getValue();
        }
        return Float.valueOf(f.floatValue());
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final Display f() {
        return (Display) this.i.getValue();
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.IDisplay
    public final Display g() {
        return (Display) this.h.getValue();
    }
}
