package com.oplus.gallery.foundation.util.ext;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.kg8;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: LiveDataExt.kt */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001¨\u0006\u0002"}, d2 = {"com/oplus/gallery/foundation/util/ext/LiveDataExtKt$observeOnce$observer$1", "Landroidx/lifecycle/Observer;", "libutil_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class LiveDataExtKt$observeOnce$observer$1 implements Observer<Object> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Function1<Object, Boolean> f14059a;
    public final /* synthetic */ LiveData<Object> b;

    /* compiled from: LiveDataExt.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "observeOnce::handle:success";
        }
    }

    public LiveDataExtKt$observeOnce$observer$1(LiveData liveData, Function1 function1) {
        this.f14059a = function1;
        this.b = liveData;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        if (this.f14059a.invoke(obj).booleanValue()) {
            kg8.i("LiveDataExt.kt", a.INSTANCE, 2);
            this.b.removeObserver(this);
        }
    }
}
