package com.oplus.aiunit.vision;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ViewHolder;
import com.coui.appcompat.AccessibilityUtils.COUIAccessibilityUtil;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BaseDataDiffer.kt */
/* loaded from: classes8.dex */
public class mj5<VH extends RecyclerView.ViewHolder> implements c6n {

    /* renamed from: a  reason: collision with root package name */
    public final RecyclerView.Adapter<VH> f7201a;
    public final String b = "DiffNotifyCallback.".concat(getClass().getSimpleName());

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onChanged notify, thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName();
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onInserted notify thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName();
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<String> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onMoved notify,thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName();
        }
    }

    /* compiled from: BaseDataDiffer.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onRemoved notify, thread:" + Thread.currentThread().getId() + COUIAccessibilityUtil.ENABLED_ACCESSIBILITY_SERVICES_SEPARATOR + Thread.currentThread().getName();
        }
    }

    public mj5(RecyclerView.Adapter<VH> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "rvAdapter");
        this.f7201a = adapter;
    }

    @Override // com.oplus.aiunit.vision.c6n
    public final void a(int i, int i2) {
        int b2 = b(i);
        kg8.c(this.b, 3, a.INSTANCE);
        this.f7201a.notifyItemRangeChanged(b2, i2, null);
    }

    @Override // com.oplus.aiunit.vision.c6n
    public void onInserted(int i, int i2) {
        int b2 = b(i);
        kg8.c(this.b, 3, b.INSTANCE);
        this.f7201a.notifyItemRangeInserted(b2, i2);
    }

    @Override // com.oplus.aiunit.vision.c6n
    public final void onMoved(int i, int i2) {
        int b2 = b(i);
        int b3 = b(i2);
        kg8.c(this.b, 3, c.INSTANCE);
        this.f7201a.notifyItemMoved(b2, b3);
    }

    @Override // com.oplus.aiunit.vision.c6n
    public void onRemoved(int i, int i2) {
        int b2 = b(i);
        kg8.c(this.b, 3, d.INSTANCE);
        this.f7201a.notifyItemRangeRemoved(b2, i2);
    }

    public int b(int i) {
        return i;
    }
}
