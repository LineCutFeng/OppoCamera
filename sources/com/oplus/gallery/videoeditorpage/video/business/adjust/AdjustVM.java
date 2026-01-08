package com.oplus.gallery.videoeditorpage.video.business.adjust;

import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.av;
import com.oplus.aiunit.vision.brc;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.cv;
import com.oplus.aiunit.vision.fv;
import com.oplus.aiunit.vision.igm;
import com.oplus.aiunit.vision.ipa;
import com.oplus.aiunit.vision.jv;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.lv;
import com.oplus.aiunit.vision.mh5;
import com.oplus.aiunit.vision.mv;
import com.oplus.aiunit.vision.nv;
import com.oplus.aiunit.vision.sl6;
import com.oplus.aiunit.vision.vv;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.effect.clip.BaseVideoClipEffect;
import com.oplus.gallery.videoeditorpage.video.business.base.EditorBaseViewModel;
import com.oplus.gallery.videoeditorpage.video.controler.EditorControlView;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: AdjustVM.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM;", "Lcom/oplus/gallery/videoeditorpage/video/business/base/EditorBaseViewModel;", "Landroidx/lifecycle/LifecycleObserver;", "AdjustVMFactory", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdjustVM.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdjustVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,685:1\n1#2:686\n215#3,2:687\n215#3,2:689\n1864#4,3:691\n1864#4,3:694\n1864#4,3:697\n13404#5,3:700\n*S KotlinDebug\n*F\n+ 1 AdjustVM.kt\ncom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM\n*L\n253#1:687,2\n291#1:689,2\n381#1:691,3\n404#1:694,3\n501#1:697,3\n570#1:700,3\n*E\n"})
/* loaded from: classes11.dex */
public final class AdjustVM extends EditorBaseViewModel implements LifecycleObserver {
    public static final Lazy<String> n = LazyKt.lazy(a.INSTANCE);

    /* renamed from: a  reason: collision with root package name */
    public final ch6 f15704a;
    public final EditorControlView b;
    public final MutableLiveData<jv> f;
    public boolean h;
    public BaseVideoClipEffect i;
    public fv j;
    public final MutableLiveData k;
    public cv m;
    public final Lazy c = LazyKt.lazy(new nv(this));
    public final Lazy d = LazyKt.lazy(new mv(this));
    public final Lazy e = LazyKt.lazy(new lv(this));
    public fv g = new fv();
    public final Lazy l = LazyKt.lazy(new vv(this));

    /* compiled from: AdjustVM.kt */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/video/business/adjust/AdjustVM$AdjustVMFactory;", "Landroidx/lifecycle/ViewModelProvider$Factory;", "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes11.dex */
    public static final class AdjustVMFactory implements ViewModelProvider.Factory {

        /* renamed from: a  reason: collision with root package name */
        public final Application f15705a;
        public final ch6 b;
        public final EditorControlView c;

        public AdjustVMFactory(Application application, ch6 ch6, EditorControlView editorControlView, igm igm) {
            Intrinsics.checkNotNullParameter(application, "application");
            Intrinsics.checkNotNullParameter(ch6, "engine");
            Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
            this.f15705a = application;
            this.b = ch6;
            this.c = editorControlView;
        }

        @Override // androidx.lifecycle.ViewModelProvider.Factory
        public final <T extends ViewModel> T create(Class<T> cls) {
            Intrinsics.checkNotNullParameter(cls, "modelClass");
            if (cls.isAssignableFrom(AdjustVM.class)) {
                return new AdjustVM(this.f15705a, this.b, this.c);
            }
            throw new IllegalArgumentException("Unknown ViewModel class");
        }
    }

    /* compiled from: AdjustVM.kt */
    /* loaded from: classes11.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Context context = zt4.f13129a;
            if (context == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
                context = null;
            }
            return mh5.d(context, R$string.videoeditor_adjust, "en");
        }
    }

    /* compiled from: AdjustVM.kt */
    /* loaded from: classes11.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[emitAdjustFx] getClipStartEndTime returned null";
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustVM(Application application, ch6 ch6, EditorControlView editorControlView) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(ch6, "editorEngine");
        Intrinsics.checkNotNullParameter(editorControlView, "editorControlView");
        this.f15704a = ch6;
        this.b = editorControlView;
        MutableLiveData<jv> mutableLiveData = new MutableLiveData<>();
        this.f = mutableLiveData;
        this.k = mutableLiveData;
    }

    public final void A(int i, boolean z) {
        Pair pair;
        ch6 ch6 = this.f15704a;
        Intrinsics.checkNotNullParameter(ch6, "engine");
        ipa y = EditorBaseViewModel.y(ch6);
        BaseVideoClipEffect baseVideoClipEffect = null;
        if (y == null) {
            pair = null;
        } else {
            brc brc = (brc) y;
            long inPoint = brc.getInPoint();
            pair = new Pair(Long.valueOf(inPoint), Long.valueOf(brc.getDuration() + inPoint));
        }
        if (pair == null) {
            kg8.s("AdjustVM", 3, null, b.INSTANCE, 4);
            return;
        }
        cv cvVar = this.m;
        Lazy<String> lazy = n;
        Lazy lazy2 = this.c;
        if (cvVar != null) {
            cvVar.f3001a = z;
            ArrayList c = this.g.c(i);
            Intrinsics.checkNotNullParameter(c, "<set-?>");
            cvVar.b = c;
            ArrayList b2 = this.g.b(Integer.valueOf(i));
            Intrinsics.checkNotNullParameter(b2, "<set-?>");
            cvVar.c = b2;
            ArrayList a2 = this.g.a(i);
            Intrinsics.checkNotNullParameter(a2, "<set-?>");
            cvVar.d = a2;
            cvVar.e = ((Number) pair.getFirst()).longValue();
            cvVar.f = ((Number) pair.getSecond()).longValue();
            String str = (String) lazy2.getValue();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            cvVar.g = str;
            String str2 = (String) lazy2.getValue();
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            cvVar.h = str2;
            String value = lazy.getValue();
            Intrinsics.checkNotNullParameter(value, "<set-?>");
            cvVar.i = value;
        } else {
            this.m = new cv(z, this.g.c(i), this.g.b(Integer.valueOf(i)), this.g.a(i), ((Number) pair.getFirst()).longValue(), ((Number) pair.getSecond()).longValue(), (String) lazy2.getValue(), (String) lazy2.getValue(), lazy.getValue());
        }
        ipa C = C();
        if (C != null) {
            baseVideoClipEffect = C.j(this.m);
        }
        this.i = baseVideoClipEffect;
        this.b.b(ch6.B(), true);
    }

    public final void B(boolean z) {
        Boolean bool;
        av avVar;
        av avVar2 = (av) this.g.f4288a.get(0);
        if (avVar2 != null) {
            bool = Boolean.valueOf(avVar2.e);
        } else {
            bool = null;
        }
        if (!Intrinsics.areEqual(Boolean.valueOf(z), bool) && (avVar = (av) this.g.f4288a.get(0)) != null) {
            avVar.e = z;
        }
    }

    public final ipa C() {
        return (ipa) this.e.getValue();
    }

    public final ArrayList<sl6> D() {
        return (ArrayList) this.d.getValue();
    }

    public final boolean E() {
        boolean z;
        fv fvVar = this.g;
        if (fvVar.r.contains(Integer.valueOf(fvVar.s))) {
            return false;
        }
        av avVar = (av) this.g.f4288a.get(0);
        if (avVar == null || !avVar.e) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return true;
        }
        return false;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: com.oplus.aiunit.vision.jv */
    /* JADX WARN: Multi-variable type inference failed */
    public final void F() {
        Unit unit;
        Number number;
        fv fvVar;
        Iterator<T> it = D().iterator();
        int i = 0;
        while (true) {
            unit = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            sl6 sl6 = (sl6) next;
            boolean z = true;
            if (i != 0) {
                if (this.i == null || (fvVar = this.j) == null) {
                    number = Float.valueOf(0.0f);
                } else {
                    number = Integer.valueOf((int) ((Number) fv.e(fvVar, Integer.valueOf(i), 2).getFirst()).floatValue());
                }
                if (this.i == null) {
                    fv fvVar2 = this.j;
                    if (fvVar2 != null) {
                        fv.i(fvVar2, 0.0f, i, AdjustState.ENABLE, 8);
                    }
                } else {
                    fv fvVar3 = this.j;
                    if (fvVar3 != null) {
                        sl6.setDisableStyle(!((Boolean) fv.e(fvVar3, Integer.valueOf(i), 2).getSecond()).booleanValue());
                        unit = Unit.INSTANCE;
                    }
                    if (unit == null) {
                        sl6.setDisableStyle(false);
                    }
                }
                sl6.setLoadProgress(z(Float.valueOf(number.floatValue()), Float.valueOf(100.0f)));
                sl6.setOldLoadProgress(z(Float.valueOf(number.floatValue()), Float.valueOf(100.0f)));
            } else {
                fv fvVar4 = this.j;
                if (fvVar4 != null && ((Boolean) fv.e(fvVar4, 0, 2).getSecond()).booleanValue()) {
                    z = false;
                }
                sl6.setDisableStyle(z);
            }
            i = i2;
        }
        MutableLiveData<jv> mutableLiveData = this.f;
        jv value = mutableLiveData.getValue();
        if (value != 0) {
            value.a(AdjustBeanId.UPDATE_ALL_VIEW);
            value.b = this.g;
            ArrayList<sl6> D = D();
            Intrinsics.checkNotNullParameter(D, "<set-?>");
            value.g = D;
            unit = value;
        }
        mutableLiveData.setValue(unit);
    }

    public final float z(Float f, Float f2) {
        if (f == null || f2 == null || Intrinsics.areEqual(f2, 0.0f)) {
            return 0.0f;
        }
        return f.floatValue() / f2.floatValue();
    }
}
