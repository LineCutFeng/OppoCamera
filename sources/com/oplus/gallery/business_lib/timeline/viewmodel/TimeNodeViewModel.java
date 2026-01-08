package com.oplus.gallery.business_lib.timeline.viewmodel;

import android.app.Application;
import com.oplus.aiunit.vision.xsl;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TimeNodeViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimeNodeViewModel;", "Lcom/oplus/gallery/business_lib/timeline/viewmodel/TimelineViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "business_lib_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public class TimeNodeViewModel extends TimelineViewModel {
    public final String X = "AlbumDetail";
    public final Lazy Y = LazyKt.lazy(a.INSTANCE);
    public final Lazy Z = LazyKt.lazy(b.INSTANCE);

    /* compiled from: TimeNodeViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Set<? extends String>> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        /* Return type fixed from 'java.util.Set<java.lang.String>' to match base method */
        @Override // kotlin.jvm.functions.Function0
        public final Set<? extends String> invoke() {
            return SetsKt.setOf((Object[]) new String[]{"Photo", "AlbumSetTab", "SelectionAlbumSet"});
        }
    }

    /* compiled from: TimeNodeViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<a> {
        public static final b INSTANCE = new b();

        /* compiled from: TimeNodeViewModel.kt */
        /* loaded from: classes8.dex */
        public static final class a extends xsl {

            /* renamed from: a  reason: collision with root package name */
            public final boolean f13674a = true;

            @Override // com.oplus.aiunit.vision.xsl
            public final <T> String e(T t) {
                return "TimeNodeAlbumDetailLoad";
            }

            @Override // com.oplus.aiunit.vision.xsl
            public final boolean f() {
                return this.f13674a;
            }
        }

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public TimeNodeViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
    }

    @Override // com.oplus.aiunit.vision.yca
    public String getId() {
        return this.X;
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.aiunit.vision.yca
    public final Set<String> getLinkages() {
        return (Set) this.Y.getValue();
    }

    @Override // com.oplus.aiunit.vision.yca
    public final xsl getTaskConfigStrategy() {
        return (xsl) this.Z.getValue();
    }

    @Override // com.oplus.gallery.business_lib.timeline.viewmodel.TimelineViewModel, com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        a aVar;
        super.onResume();
        e eVar = this.p;
        if (eVar != null) {
            aVar = eVar.e;
        } else {
            aVar = null;
        }
        f0(TimelineViewModel.H(this, aVar, "onResume"), true);
    }
}
