package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common;

import android.net.Uri;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.q15;
import com.oplus.aiunit.vision.q8h;
import com.oplus.aiunit.vision.ra3;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GifSynthesisDataManager.kt */
@SourceDebugExtension({"SMAP\nGifSynthesisDataManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisDataManager.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifSynthesisDataManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,194:1\n1855#2,2:195\n*S KotlinDebug\n*F\n+ 1 GifSynthesisDataManager.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/common/GifSynthesisDataManager\n*L\n158#1:195,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GifSynthesisDataManager {

    /* renamed from: a  reason: collision with root package name */
    public final q8h f15272a;
    public Uri b;
    public int c;
    public long d;
    public int e;
    public final a f = new a(null);
    public final Lazy g = LazyKt.lazy(new Function0<GifSynthesisViewModel>(this) { // from class: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$previewViewModel$2
        final /* synthetic */ GifSynthesisDataManager this$0;

        {
            this.this$0 = r1;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GifSynthesisViewModel invoke() {
            return (GifSynthesisViewModel) new ViewModelProvider(this.this$0.f15272a.r0(), new ViewModelProvider.AndroidViewModelFactory(this.this$0, this.this$0.f15272a.r0().getApplication()) { // from class: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$previewViewModel$2.1

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ GifSynthesisDataManager f15275a;

                {
                    this.f15275a = r1;
                    Intrinsics.checkNotNull(r2);
                }

                @Override // androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory, androidx.lifecycle.ViewModelProvider.NewInstanceFactory, androidx.lifecycle.ViewModelProvider.Factory
                public final <T extends ViewModel> T create(Class<T> cls) {
                    Intrinsics.checkNotNullParameter(cls, "modelClass");
                    T t = (T) super.create(cls);
                    if (t instanceof LifecycleObserver) {
                        this.f15275a.f15272a.r0().getLifecycle().addObserver((LifecycleObserver) t);
                    }
                    return t;
                }
            }).get(GifSynthesisViewModel.class);
        }
    });
    public final Lazy h = LazyKt.lazy(new c(this));

    /* compiled from: GifSynthesisDataManager.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public int f15273a;
        public String b;
        public List<fue> c;
        public List<fue> d;
        public List<b> e;
        public String f;

        public a() {
            this(null);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f15273a == aVar.f15273a && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && Intrinsics.areEqual(this.d, aVar.d) && Intrinsics.areEqual(this.e, aVar.e) && Intrinsics.areEqual(this.f, aVar.f)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f.hashCode() + ra3.a(this.e, ra3.a(this.d, ra3.a(this.c, nl.b(this.b, Integer.hashCode(this.f15273a) * 31, 31), 31), 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GifSynthesisData(jumpType=");
            sb.append(this.f15273a);
            sb.append(", originSetPath=");
            sb.append(this.b);
            sb.append(", filterCShotPath=");
            sb.append(this.c);
            sb.append(", picturePathList=");
            sb.append(this.d);
            sb.append(", oliveThumbnailDataList=");
            sb.append(this.e);
            sb.append(", itemPath=");
            return q15.a(sb, this.f, ')');
        }

        public a(Object obj) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            Intrinsics.checkNotNullParameter("", "originSetPath");
            Intrinsics.checkNotNullParameter(arrayList, "filterCShotPath");
            Intrinsics.checkNotNullParameter(arrayList2, "picturePathList");
            Intrinsics.checkNotNullParameter(arrayList3, "oliveThumbnailDataList");
            Intrinsics.checkNotNullParameter("", "itemPath");
            this.f15273a = 1;
            this.b = "";
            this.c = arrayList;
            this.d = arrayList2;
            this.e = arrayList3;
            this.f = "";
        }
    }

    /* compiled from: GifSynthesisDataManager.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final fue f15274a;
        public final long b;

        public b() {
            this(null, 0, 3);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Intrinsics.areEqual(this.f15274a, bVar.f15274a) && this.b == bVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.b) + (this.f15274a.hashCode() * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("OliveThumbnailData(path=");
            sb.append(this.f15274a);
            sb.append(", timeMs=");
            return mu7.a(sb, this.b, ')');
        }

        public b(fue fue, long j, int i) {
            if ((i & 1) != 0) {
                fue = fue.b("");
                Intrinsics.checkNotNullExpressionValue(fue, "fromString(...)");
            }
            j = (i & 2) != 0 ? -1 : j;
            Intrinsics.checkNotNullParameter(fue, "path");
            this.f15274a = fue;
            this.b = j;
        }
    }

    /* compiled from: GifSynthesisDataManager.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<GifSynthesisAddPhotoViewModel> {
        final /* synthetic */ GifSynthesisDataManager this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(GifSynthesisDataManager gifSynthesisDataManager) {
            super(0);
            this.this$0 = gifSynthesisDataManager;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GifSynthesisAddPhotoViewModel invoke() {
            return (GifSynthesisAddPhotoViewModel) new ViewModelProvider(this.this$0.f15272a.r0()).get(GifSynthesisAddPhotoViewModel.class);
        }
    }

    public GifSynthesisDataManager(q8h q8h) {
        Intrinsics.checkNotNullParameter(q8h, "pictureContext");
        this.f15272a = q8h;
    }

    public final GifSynthesisAddPhotoViewModel a() {
        return (GifSynthesisAddPhotoViewModel) this.h.getValue();
    }

    public final GifSynthesisViewModel b() {
        return (GifSynthesisViewModel) this.g.getValue();
    }
}
