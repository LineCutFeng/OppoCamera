package com.oplus.gallery.sharedalbumpage.model;

import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.oplus.aiunit.vision.nl;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: SharedAlbumSingleLiveData.kt */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/sharedalbumpage/model/SharedAlbumSingleLiveData;", ExifInterface.GPS_DIRECTION_TRUE, "Landroidx/lifecycle/MutableLiveData;", "<init>", "()V", "sharedalbum_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class SharedAlbumSingleLiveData<T> extends MutableLiveData<T> {

    /* renamed from: a  reason: collision with root package name */
    public final AtomicBoolean f15416a = new AtomicBoolean(false);

    /* compiled from: SharedAlbumSingleLiveData.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<T, Unit> {
        final /* synthetic */ Observer<? super T> $observer;
        final /* synthetic */ SharedAlbumSingleLiveData<T> this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumSingleLiveData<T> sharedAlbumSingleLiveData, Observer<? super T> observer) {
            super(1);
            this.this$0 = sharedAlbumSingleLiveData;
            this.$observer = observer;
        }

        @Override // kotlin.jvm.functions.Function1
        public final void invoke(T t) {
            nl.f("observe dispatchValue = ", this.this$0.f15416a.get(), "SharedAlbumSingleLiveData", null);
            if (this.this$0.f15416a.compareAndSet(true, false)) {
                this.$observer.onChanged(t);
            }
        }
    }

    /* compiled from: SharedAlbumSingleLiveData.kt */
    /* loaded from: classes10.dex */
    public static final class b implements Observer, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Function1 f15417a;

        public b(a aVar) {
            Intrinsics.checkNotNullParameter(aVar, "function");
            this.f15417a = aVar;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f15417a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f15417a;
        }

        public final int hashCode() {
            return this.f15417a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f15417a.invoke(obj);
        }
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner lifecycleOwner, Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        super.observe(lifecycleOwner, new b(new a(this, observer)));
    }

    @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
    public final void setValue(T t) {
        this.f15416a.set(true);
        super.setValue(t);
    }
}
