package com.oplus.gallery.business_lib.saver;

import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.c2b;
import com.oplus.aiunit.vision.mcj;
import com.oplus.aiunit.vision.ncj;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SaveStateLiveData.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/business_lib/saver/SaveStateLiveData;", "Landroidx/lifecycle/MutableLiveData;", "Lcom/oplus/aiunit/vision/mcj;", "<init>", "()V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class SaveStateLiveData extends MutableLiveData<mcj> {

    /* renamed from: a  reason: collision with root package name */
    public final c2b f13598a = new c2b(this, 1);
    public final Lazy b = LazyKt.lazy(a.INSTANCE);
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* compiled from: SaveStateLiveData.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Handler> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    public static void a(SaveStateLiveData saveStateLiveData) {
        Intrinsics.checkNotNullParameter(saveStateLiveData, "this$0");
        super.postValue(new ncj(0));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void postValue(Object obj) {
        mcj mcj = (mcj) obj;
        AtomicBoolean atomicBoolean = this.c;
        if (atomicBoolean.get()) {
            ((Handler) this.b.getValue()).removeCallbacks(this.f13598a);
            atomicBoolean.set(false);
        }
        super.postValue(mcj);
    }
}
