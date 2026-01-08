package com.oplus.gallery.videoeditorpage.video.business.ringtone;

import android.app.Application;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.eme;
import com.oplus.aiunit.vision.f4j;
import com.oplus.aiunit.vision.ii7;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.rpa;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseViewModel;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: EditorRingtoneVM.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/ringtone/EditorRingtoneVM;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "RingtoneVMFactory", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class EditorRingtoneVM extends EditorBaseViewModel implements LifecycleObserver {

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15787a;
    public final MutableLiveData<Integer> b;
    public final MutableLiveData c;
    public final MutableLiveData<Long> d;
    public final MutableLiveData e;
    public final MutableLiveData<Float> f;
    public final MutableLiveData g;
    public final MutableLiveData<eme<f4j>> h;
    public final MutableLiveData i;
    public boolean j;
    public final b k = new b(this);
    public final a l = new a(this);

    /* compiled from: EditorRingtoneVM.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/ringtone/EditorRingtoneVM$RingtoneVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static final class RingtoneVMFactory implements ViewModelProvider.Factory {

        /* renamed from: a  reason: collision with root package name */
        public final Application f15788a;
        public final ch6 b;

        public RingtoneVMFactory(Application application, ch6 ch6) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(ch6, "engine");
            this.f15788a = application;
            this.b = ch6;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            if (cls.isAssignableFrom(EditorRingtoneVM.class)) {
                return new EditorRingtoneVM(this.f15788a, this.b);
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }

    /* compiled from: EditorRingtoneVM.kt */
    /* loaded from: classes11.dex */
    public static final class a implements ii7<f4j> {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorRingtoneVM f15789a;

        public a(EditorRingtoneVM editorRingtoneVM) {
            this.f15789a = editorRingtoneVM;
        }

        @Override // com.oplus.aiunit.vision.ii7
        public final void a(float f) {
            this.f15789a.f.postValue(Float.valueOf(f));
        }

        @Override // com.oplus.aiunit.vision.ii7
        public final void b(eme<f4j> eme) {
            Intrinsics.checkNotNullParameter(eme, "outputData");
            this.f15789a.h.postValue(eme);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public EditorRingtoneVM(Application application, ch6 ch6) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        this.f15787a = ch6;
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>(-1);
        this.b = mutableLiveData;
        this.c = mutableLiveData;
        MutableLiveData<Long> mutableLiveData2 = new MutableLiveData<>();
        this.d = mutableLiveData2;
        this.e = mutableLiveData2;
        MutableLiveData<Float> mutableLiveData3 = new MutableLiveData<>();
        this.f = mutableLiveData3;
        this.g = mutableLiveData3;
        MutableLiveData<eme<f4j>> mutableLiveData4 = new MutableLiveData<>();
        this.h = mutableLiveData4;
        this.i = mutableLiveData4;
    }

    public static final void z(EditorRingtoneVM editorRingtoneVM) {
        int i;
        MutableLiveData<Integer> mutableLiveData = editorRingtoneVM.b;
        if (editorRingtoneVM.f15787a.J()) {
            i = 1;
        } else {
            i = 2;
        }
        mutableLiveData.postValue(Integer.valueOf(i));
    }

    public final long A() {
        return this.f15787a.C();
    }

    /* compiled from: EditorRingtoneVM.kt */
    /* loaded from: classes11.dex */
    public static final class b implements rpa {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ EditorRingtoneVM f15790a;

        /* compiled from: EditorRingtoneVM.kt */
        /* loaded from: classes11.dex */
        public static final class a extends Lambda implements Function0<String> {
            public static final a INSTANCE = new a();

            public a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackEOF]";
            }
        }

        /* compiled from: EditorRingtoneVM.kt */
        /* renamed from: com.oplus.gallery.videoeditorpage.video.business.ringtone.EditorRingtoneVM$b$b  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1043b extends Lambda implements Function0<String> {
            public static final C1043b INSTANCE = new C1043b();

            public C1043b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackPreloadingCompletion]";
            }
        }

        /* compiled from: EditorRingtoneVM.kt */
        /* loaded from: classes11.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "IVideoPlayerListener [onPlaybackStopped]";
            }
        }

        public b(EditorRingtoneVM editorRingtoneVM) {
            this.f15790a = editorRingtoneVM;
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void Q0(long j) {
            this.f15790a.d.postValue(Long.valueOf(j));
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void U() {
            kg8.c("EditorRingtoneVM", 3, C1043b.INSTANCE);
            EditorRingtoneVM.z(this.f15790a);
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void onHardwareError(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "stringInfo");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void p() {
            kg8.c("EditorRingtoneVM", 3, c.INSTANCE);
            EditorRingtoneVM.z(this.f15790a);
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void s0(long j) {
            kg8.c("EditorRingtoneVM", 3, a.INSTANCE);
            EditorRingtoneVM editorRingtoneVM = this.f15790a;
            EditorRingtoneVM.z(editorRingtoneVM);
            editorRingtoneVM.j = true;
            editorRingtoneVM.b.postValue(3);
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void u1(int i, String str) {
            Intrinsics.checkNotNullParameter(str, "exceptionString");
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void L(long j, boolean z) {
        }

        @Override // com.oplus.aiunit.vision.rpa
        public final void d1(long j, long j2, boolean z) {
        }
    }
}
