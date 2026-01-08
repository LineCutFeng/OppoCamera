package com.oplus.vfxsdk.naive.coe.engine;

import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Material.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Lcom/oplus/vfxsdk/naive/coe/engine/Material;", "Lcom/oplus/vfxsdk/naive/coe/engine/NativeObject;", "", "naiveEngine.1.2.2_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class Material extends NativeObject {

    /* renamed from: a */
    public final ArrayList<Pass> f16224a = new ArrayList<>();
    public final ConcurrentLinkedQueue<ParameterEntry<?>> b = new ConcurrentLinkedQueue<>();

    public Material(NativeEngine nativeEngine) {
        Intrinsics.checkNotNullParameter(nativeEngine, "engine");
        Object obj = nativeEngine.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            this.mEngine = nativeEngine;
            if (nativeEngine.CheckHandle()) {
                this.mNativeHandle = nativeInit(this.mEngine.mNativeHandle);
            }
            this.mEngine.setNativeObjectLocked(this);
            Unit unit = Unit.INSTANCE;
        }
    }

    /* access modifiers changed from: private */
    @JvmStatic
    public static final native void nativeAddPass(long j, long j2);

    /* access modifiers changed from: private */
    @JvmStatic
    public static final native float nativeGetFloatProperty(long j, String str, long j2);

    @JvmStatic
    public static final native long nativeInit(long j);

    @JvmStatic
    private static final native <T> void nativeSetProperty(long j, String str, T[] tArr, boolean z, int i, long j2);

    /* access modifiers changed from: private */
    @JvmStatic
    public static final native void nativeSetPropertyBatch(long j, ArrayList<ParameterEntry<?>> arrayList, long j2);

    public final Pass d(int i) {
        if (i >= 0) {
            ArrayList<Pass> arrayList = this.f16224a;
            if (i < arrayList.size()) {
                return arrayList.get(i);
            }
        }
        return null;
    }

    public final void e(String str, boolean z, int i, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(objArr, "values");
        Object obj = this.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeSetProperty(this.mNativeHandle, str, objArr, z, i, this.mEngine.mNativeHandle);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void f(String str, Object... objArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(objArr, "values");
        Object obj = this.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                nativeSetProperty(this.mNativeHandle, str, objArr, false, 0, this.mEngine.mNativeHandle);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final <T> void g(int i, String str, boolean z, int i2, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        Object obj = this.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                this.b.add(new ParameterEntry<>(i, str, z, i2, tArr));
            }
        }
    }

    public final <T> void h(int i, String str, T... tArr) {
        Intrinsics.checkNotNullParameter(str, "paraName");
        Intrinsics.checkNotNullParameter(tArr, "values");
        Object obj = this.mLock;
        Intrinsics.checkNotNullExpressionValue(obj, "mLock");
        synchronized (obj) {
            if (this.mNativeHandle != 0 && CheckEngine()) {
                this.b.add(new ParameterEntry<>(i, str, false, 0, tArr));
            }
        }
    }
}
