package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.util.SizeF;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.oplus.aiunit.filllight.data.RequestParamConstant;
import com.oplus.aiunit.vision.b69;
import com.oplus.aiunit.vision.c19;
import com.oplus.aiunit.vision.c69;
import com.oplus.aiunit.vision.d19;
import com.oplus.aiunit.vision.d32;
import com.oplus.aiunit.vision.d69;
import com.oplus.aiunit.vision.db1;
import com.oplus.aiunit.vision.din;
import com.oplus.aiunit.vision.eqa;
import com.oplus.aiunit.vision.fqa;
import com.oplus.aiunit.vision.fue;
import com.oplus.aiunit.vision.fwb;
import com.oplus.aiunit.vision.ga1;
import com.oplus.aiunit.vision.gy6;
import com.oplus.aiunit.vision.hba;
import com.oplus.aiunit.vision.i0d;
import com.oplus.aiunit.vision.i59;
import com.oplus.aiunit.vision.jpa;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l07;
import com.oplus.aiunit.vision.l39;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.orn;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r6e;
import com.oplus.aiunit.vision.rcn;
import com.oplus.aiunit.vision.rxi;
import com.oplus.aiunit.vision.sxi;
import com.oplus.aiunit.vision.t3e;
import com.oplus.aiunit.vision.t90;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tjd;
import com.oplus.aiunit.vision.txi;
import com.oplus.aiunit.vision.u8b;
import com.oplus.aiunit.vision.v3e;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w52;
import com.oplus.aiunit.vision.w59;
import com.oplus.aiunit.vision.x39;
import com.oplus.aiunit.vision.x59;
import com.oplus.aiunit.vision.y09;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.foundation.codec.extend.HdrTransformData;
import com.oplus.gallery.foundation.codec.extend.HdrTransformDataStruct;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainer;
import com.oplus.gallery.foundation.fileaccess.extension.OpenFileMode;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.dataloader.GifContentType;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: GifSynthesisViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003\u0006\u0007\bB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel;", "Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/BaseLoadingViewModel;", "Landroid/app/Application;", "application", "<init>", "(Landroid/app/Application;)V", "GifContentSizeType", com.baidu.mapauto.auth.net.a.b, "b", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nGifSynthesisViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 4 Timing.kt\nkotlin/system/TimingKt\n+ 5 StandardExt.kt\ncom/oplus/gallery/foundation/util/ext/StandardExtKt\n+ 6 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 7 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 8 CloseableExt.kt\ncom/oplus/gallery/foundation/util/ext/CloseableExtKt\n+ 9 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1718:1\n1#2:1719\n1#2:1778\n1#2:1785\n314#3,11:1720\n314#3,11:1731\n314#3,11:1759\n17#4,5:1742\n22#4:1750\n46#5,3:1747\n46#5,3:1751\n46#5,3:1754\n46#5,3:1781\n29#6:1757\n50#6:1798\n29#6:1799\n81#7:1758\n81#7:1800\n37#8,2:1770\n25#8,6:1772\n31#8,2:1779\n42#8:1784\n39#8,6:1786\n1855#9,2:1792\n1855#9,2:1794\n1855#9,2:1796\n*S KotlinDebug\n*F\n+ 1 GifSynthesisViewModel.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel\n*L\n1115#1:1778\n1114#1:1785\n806#1:1720,11\n826#1:1731,11\n1059#1:1759,11\n906#1:1742,5\n906#1:1750\n909#1:1747,3\n938#1:1751,3\n939#1:1754,3\n1123#1:1781,3\n947#1:1757\n1647#1:1798\n1647#1:1799\n947#1:1758\n1647#1:1800\n1114#1:1770,2\n1115#1:1772,6\n1115#1:1779,2\n1114#1:1784\n1114#1:1786,6\n1155#1:1792,2\n1265#1:1794,2\n1312#1:1796,2\n*E\n"})
/* loaded from: classes10.dex */
public final class GifSynthesisViewModel extends BaseLoadingViewModel {
    public Bitmap i;
    public d19 p;
    public GifSynthesisDataManager.a q;
    public t3e r;
    public r6e s;
    public b t;
    public final Lazy u;
    public Deferred v;
    public Deferred w;
    public boolean x;
    public volatile boolean y;
    public float b = 0.5f;
    public ClipRatio c = ClipRatio.RATIO_ORIGINAL;
    public PlayOrder d = PlayOrder.ORDER_POSITIVE;
    public boolean e = true;
    public String f = "1";
    public SizeF g = new SizeF(0.0f, 0.0f);
    public boolean h = true;
    public final Lazy j = LazyKt.lazy(new p(this));
    public final MutableLiveData<OperateMode> k = new MutableLiveData<>();
    public final MutableLiveData<Bitmap> l = new MutableLiveData<>();
    public final MutableLiveData<List<fue>> m = new MutableLiveData<>();
    public final MutableLiveData<List<GifSynthesisDataManager.b>> n = new MutableLiveData<>();
    public final MutableLiveData<a> o = new MutableLiveData<>();

    /* compiled from: GifSynthesisViewModel.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/pictureeditorpage/app/gifsynthesis/viewmodel/GifSynthesisViewModel$GifContentSizeType;", "", "loadType", "", "(Ljava/lang/String;II)V", "getLoadType$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease", "()I", "MicroThumb", "PreviewThumb", "pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class GifContentSizeType extends Enum<GifContentSizeType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ GifContentSizeType[] $VALUES;
        public static final GifContentSizeType MicroThumb = new GifContentSizeType("MicroThumb", 0, 1);
        public static final GifContentSizeType PreviewThumb = new GifContentSizeType("PreviewThumb", 1, 2);
        private final int loadType;

        private static final /* synthetic */ GifContentSizeType[] $values() {
            return new GifContentSizeType[]{MicroThumb, PreviewThumb};
        }

        static {
            GifContentSizeType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private GifContentSizeType(String str, int i, int i2) {
            this.loadType = i2;
        }

        public static EnumEntries<GifContentSizeType> getEntries() {
            return $ENTRIES;
        }

        public static GifContentSizeType valueOf(String str) {
            return (GifContentSizeType) Enum.valueOf(GifContentSizeType.class, str);
        }

        public static GifContentSizeType[] values() {
            return (GifContentSizeType[]) $VALUES.clone();
        }

        public final int getLoadType$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease() {
            return this.loadType;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static abstract class a {

        /* compiled from: GifSynthesisViewModel.kt */
        /* renamed from: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0986a extends a {

            /* renamed from: a  reason: collision with root package name */
            public final String f15284a;

            public C0986a(String str, String str2) {
                Intrinsics.checkNotNullParameter(str, "filePath");
                Intrinsics.checkNotNullParameter(str2, "fileName");
                this.f15284a = str;
            }
        }

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class b extends a {

            /* renamed from: a  reason: collision with root package name */
            public final int f15285a;
            public final String b;

            public b(int i, String str) {
                Intrinsics.checkNotNullParameter(str, "fileName");
                this.f15285a = i;
                this.b = str;
            }
        }

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class c extends a {

            /* renamed from: a  reason: collision with root package name */
            public final double f15286a;

            public c(double d) {
                this.f15286a = d;
            }
        }

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class d extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final d f15287a = new d();
        }

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class e extends a {

            /* renamed from: a  reason: collision with root package name */
            public static final e f15288a = new e();
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final long f15289a;
        public final long b;
        public final long c;
        public final long d;

        public b() {
            this(0, 0, 0, 0);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (this.f15289a == bVar.f15289a && this.b == bVar.b && this.c == bVar.c && this.d == bVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Long.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, Long.hashCode(this.f15289a) * 31, 31), 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("VideoInfo(offset=");
            sb.append(this.f15289a);
            sb.append(", length=");
            sb.append(this.b);
            sb.append(", videoStartUs=");
            sb.append(this.c);
            sb.append(", videoEndUs=");
            return mu7.a(sb, this.d, ')');
        }

        public b(long j, long j2, long j3, long j4) {
            this.f15289a = j;
            this.b = j2;
            this.c = j3;
            this.d = j4;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class c {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15290a;

        static {
            int[] iArr = new int[PlayOrder.values().length];
            try {
                iArr[PlayOrder.ORDER_POSITIVE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlayOrder.ORDER_REVERSE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlayOrder.ORDER_FETCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f15290a = iArr;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$cancelGifSynthesis$1", f = "GifSynthesisViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super d> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                d19 d19 = this.this$0.p;
                if (d19 != null) {
                    kg8.i("GifConvertEngine", c19.INSTANCE, 2);
                    if (!d19.j) {
                        d19.j = true;
                        d19.f.a();
                        try {
                            File file = new File(d19.b);
                            if (file.exists()) {
                                file.delete();
                            }
                        } catch (IOException e) {
                            kg8.o("GifConvertEngine", "deleteFile " + e.getMessage(), null);
                        }
                        d19.h.clear();
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<ga1> {
        final /* synthetic */ Application $application;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Application application, GifSynthesisViewModel gifSynthesisViewModel) {
            super(0);
            this.$application = application;
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ga1 invoke() {
            return new ga1(this.$application, this.this$0.getSession(), ViewModelKt.getViewModelScope(this.this$0));
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel", f = "GifSynthesisViewModel.kt", i = {0}, l = {1025}, m = "getBitmapResourceFromDisCache", n = {"this"}, s = {"L$0"})
    /* loaded from: classes10.dex */
    public static final class f extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super f> continuation) {
            super(continuation);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.K(0, this);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getBitmapResourceFromDisCache] failed to get bitmap.";
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel", f = "GifSynthesisViewModel.kt", i = {0, 0}, l = {1173, 1181}, m = "gifSynthesis", n = {"this", "size"}, s = {"L$0", "L$1"})
    /* loaded from: classes10.dex */
    public static final class h extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super h> continuation) {
            super(continuation);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.S(null, this);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class i<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ GifSynthesisViewModel f15291a;

        public i(GifSynthesisViewModel gifSynthesisViewModel) {
            this.f15291a = gifSynthesisViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.f15291a.o.setValue((a) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class j<T> implements FlowCollector {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ GifSynthesisViewModel f15292a;

        public j(GifSynthesisViewModel gifSynthesisViewModel) {
            this.f15292a = gifSynthesisViewModel;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            this.f15292a.o.setValue((a) obj);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel", f = "GifSynthesisViewModel.kt", i = {0, 0, 0, 0}, l = {892}, m = "initOliveThumbnailParser", n = {"this", "mediaItem", "deferred", "oLivePhoto"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* loaded from: classes10.dex */
    public static final class k extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super k> continuation) {
            super(continuation);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return this.this$0.T(null, null, this);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$initOliveThumbnailParser$2$2", f = "GifSynthesisViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class l extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ qlc $mediaItem;
        final /* synthetic */ npd $oLivePhoto;
        int label;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, npd npd, Continuation<? super l> continuation) {
            super(2, continuation);
            this.this$0 = gifSynthesisViewModel;
            this.$mediaItem = qlc;
            this.$oLivePhoto = npd;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, this.$mediaItem, this.$oLivePhoto, continuation);
        }

        /* JADX INFO: finally extract failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            HdrTransformData hdrTransformData;
            din.a aVar;
            long j;
            List<Float> list;
            float f;
            GalleryApplication galleryApplication;
            AutoCloseable autoCloseable;
            RectF rectF;
            jpa b;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                Uri e = this.$mediaItem.e();
                Intrinsics.checkNotNullExpressionValue(e, "getContentUri(...)");
                npd npd = this.$oLivePhoto;
                gifSynthesisViewModel.getClass();
                long currentTimeMillis = System.currentTimeMillis();
                r6e r6e = new r6e(gifSynthesisViewModel.getContext());
                i0d i0d = npd.h;
                if (i0d == null) {
                    kg8.K("GifSynthesisViewModel", "getOrLog: microVideo is null.", null);
                    i0d = null;
                }
                if (i0d != null) {
                    din.a aVar2 = new din.a(i0d.b, i0d.c);
                    eqa fileExtendedContainer = new FileExtendedContainer();
                    try {
                        FileExtendedContainer.setDataSource$default(fileExtendedContainer, gifSynthesisViewModel.getContext(), e, (OpenFileMode) null, 4, (Object) null);
                        byte[] extensionData = fileExtendedContainer.getExtensionData("hdr.transform.data");
                        if (extensionData != null) {
                            hdrTransformData = new HdrTransformDataStruct(extensionData).a();
                        } else {
                            hdrTransformData = null;
                        }
                        CloseableKt.closeFinally(fileExtendedContainer, null);
                        String c = r6e.c(e, aVar2, new v3e(hdrTransformData));
                        if (c != null) {
                            kg8.l("GifSynthesisViewModel", 5, "[tryInitOliveVideoEngine] init engine failed: ".concat(c), null);
                        } else {
                            Uri uri = r6e.q;
                            if (uri == null) {
                                kg8.K("GifSynthesisViewModel", "getOrLog: [removeOliveVideoFuzzyEdge] sourceUri is null.", null);
                                uri = null;
                            }
                            if (uri != null) {
                                din din = r6e.r;
                                if (din == null) {
                                    kg8.K("GifSynthesisViewModel", "getOrLog: [removeOliveVideoFuzzyEdge] sourceDescriptor is null.", null);
                                    din = null;
                                }
                                if (din != null) {
                                    if (din instanceof din.a) {
                                        aVar = (din.a) din;
                                    } else {
                                        aVar = null;
                                    }
                                    if (aVar != null) {
                                        j = aVar.f3295a;
                                    } else {
                                        j = -1;
                                    }
                                    l07 b2 = gy6.b(uri, j);
                                    if (b2 != null) {
                                        list = b2.b();
                                    } else {
                                        list = null;
                                    }
                                    if (list != null) {
                                        if (list.get(0).floatValue() > 0.0f) {
                                            f = list.get(0).floatValue();
                                        } else {
                                            f = 1.0f;
                                        }
                                        Context applicationContext = gifSynthesisViewModel.getContext().getApplicationContext();
                                        if (applicationContext instanceof GalleryApplication) {
                                            galleryApplication = (GalleryApplication) applicationContext;
                                        } else {
                                            galleryApplication = null;
                                        }
                                        if (galleryApplication != null) {
                                            autoCloseable = galleryApplication.a(fqa.class);
                                        } else {
                                            autoCloseable = null;
                                        }
                                        fqa fqa = (fqa) autoCloseable;
                                        if (fqa == null || (fileExtendedContainer = fqa.a.a(fqa, uri)) == null) {
                                            rectF = null;
                                        } else {
                                            try {
                                                t90 G3 = ((orn) fileExtendedContainer).G3();
                                                if (G3 != null) {
                                                    rectF = G3.g;
                                                } else {
                                                    rectF = null;
                                                }
                                                CloseableKt.closeFinally(fileExtendedContainer, null);
                                            } finally {
                                                try {
                                                    throw th;
                                                } catch (Throwable th) {
                                                }
                                            }
                                        }
                                        if (Float.compare(1.0f, f) < 0 && (b = r6e.b()) != null) {
                                            ((rcn) b).a(list.get(0).floatValue(), rectF);
                                        }
                                    }
                                }
                            }
                            gifSynthesisViewModel.s = r6e;
                            db1.a("[tryInitOliveVideoEngine] init engine cost: ", System.currentTimeMillis() - currentTimeMillis, "GifSynthesisViewModel", null);
                        }
                    } finally {
                        try {
                            throw th;
                        } catch (Throwable th) {
                            CloseableKt.closeFinally(fileExtendedContainer, th);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((l) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onCleared";
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<String> {
        public static final n INSTANCE = new n();

        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onPause";
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(GifSynthesisViewModel gifSynthesisViewModel) {
            super(0);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "onResume autoPlay=" + this.this$0.h + " previewIsPlaying=" + this.this$0.e;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<l39<? extends Object>> {
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function2<fue, Integer, Unit> {
            final /* synthetic */ GifSynthesisViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(GifSynthesisViewModel gifSynthesisViewModel) {
                super(2);
                this.this$0 = gifSynthesisViewModel;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(fue fue, Integer num) {
                invoke(fue, num.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(fue fue, int i) {
                Intrinsics.checkNotNullParameter(fue, "path");
                GifSynthesisViewModel.F(this.this$0, fue);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(GifSynthesisViewModel gifSynthesisViewModel) {
            super(0);
            this.this$0 = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function0
        public final l39<? extends Object> invoke() {
            GifSynthesisDataManager.a aVar = this.this$0.q;
            Integer valueOf = aVar != null ? Integer.valueOf(aVar.f15273a) : null;
            if (valueOf != null && valueOf.intValue() == 2) {
                l39<? extends Object> l39 = new l39<>(2, this.this$0);
                l39.p = new a(this.this$0);
                return l39;
            }
            l39<? extends Object> l392 = new l39<>(0, this.this$0);
            l392.p = new b(this.this$0);
            return l392;
        }

        /* compiled from: GifSynthesisViewModel.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function2<GifSynthesisDataManager.b, Integer, Unit> {
            final /* synthetic */ GifSynthesisViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(GifSynthesisViewModel gifSynthesisViewModel) {
                super(2);
                this.this$0 = gifSynthesisViewModel;
            }

            public final void invoke(GifSynthesisDataManager.b bVar, int i) {
                Intrinsics.checkNotNullParameter(bVar, "oliveThumbnailData");
                String fue = bVar.f15274a.toString();
                Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
                if (fue.length() > 0) {
                    GifSynthesisViewModel.F(this.this$0, bVar.f15274a);
                    return;
                }
                long j = bVar.b;
                if (j >= 0) {
                    GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
                    gifSynthesisViewModel.getClass();
                    Job unused = BuildersKt__Builders_commonKt.launch$default(gifSynthesisViewModel, Dispatchers.getIO(), null, new x59(gifSynthesisViewModel, j, null), 2, null);
                }
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(GifSynthesisDataManager.b bVar, Integer num) {
                invoke(bVar, num.intValue());
                return Unit.INSTANCE;
            }
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class q implements d32 {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ CompletableDeferred<Boolean> f15293a;
        public final /* synthetic */ CancellableContinuation<Bitmap> b;

        public q(CompletableDeferred completableDeferred, CancellableContinuationImpl cancellableContinuationImpl) {
            this.f15293a = completableDeferred;
            this.b = cancellableContinuationImpl;
        }

        @Override // com.oplus.aiunit.vision.d32
        public final void a(Bitmap bitmap) {
            CompletableDeferred<Boolean> completableDeferred = this.f15293a;
            if (completableDeferred != null) {
                completableDeferred.complete(Boolean.TRUE);
            }
            this.b.resumeWith(Result.m99constructorimpl(bitmap));
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function1<ClipRatio, Unit> {
        final /* synthetic */ OperateMode $mode;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode) {
            super(1);
            this.this$0 = gifSynthesisViewModel;
            this.$mode = operateMode;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ClipRatio clipRatio) {
            invoke(clipRatio);
            return Unit.INSTANCE;
        }

        public final void invoke(ClipRatio clipRatio) {
            Intrinsics.checkNotNullParameter(clipRatio, "it");
            GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
            gifSynthesisViewModel.c = clipRatio;
            gifSynthesisViewModel.k.postValue(this.$mode);
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function1<Float, Unit> {
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = gifSynthesisViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f) {
            invoke(f.floatValue());
            return Unit.INSTANCE;
        }

        public final void invoke(float f) {
            this.this$0.b = f;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function1<PlayOrder, Unit> {
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = gifSynthesisViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PlayOrder playOrder) {
            invoke(playOrder);
            return Unit.INSTANCE;
        }

        public final void invoke(PlayOrder playOrder) {
            Intrinsics.checkNotNullParameter(playOrder, "it");
            this.this$0.d = playOrder;
        }
    }

    /* compiled from: GifSynthesisViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ boolean $fromUser;
        final /* synthetic */ GifSynthesisViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(GifSynthesisViewModel gifSynthesisViewModel, boolean z) {
            super(1);
            this.this$0 = gifSynthesisViewModel;
            this.$fromUser = z;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            GifSynthesisViewModel gifSynthesisViewModel = this.this$0;
            gifSynthesisViewModel.e = z;
            if (this.$fromUser) {
                gifSynthesisViewModel.h = z;
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public GifSynthesisViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "application");
        this.u = LazyKt.lazy(new e(application, this));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x003b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object D(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r6, com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager.b r7, kotlin.coroutines.Continuation r8) {
        /*
            r6.getClass()
            boolean r0 = r8 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.g
            if (r0 == 0) goto L_0x0016
            r0 = r8
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.g r0 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.g) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0016
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x001b
        L_0x0016:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.g r0 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.g
            r0.<init>(r6, r8)
        L_0x001b:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L_0x003b
            if (r2 == r4) goto L_0x0037
            if (r2 != r3) goto L_0x002f
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0074
        L_0x002f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0037:
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x005f
        L_0x003b:
            kotlin.ResultKt.throwOnFailure(r8)
            com.oplus.aiunit.vision.fue r8 = r7.f15274a
            java.lang.String r8 = r8.toString()
            java.lang.String r2 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r2)
            int r8 = r8.length()
            if (r8 <= 0) goto L_0x0051
            r8 = r4
            goto L_0x0052
        L_0x0051:
            r8 = 0
        L_0x0052:
            if (r8 == 0) goto L_0x0063
            r0.label = r4
            com.oplus.aiunit.vision.fue r7 = r7.f15274a
            java.lang.Object r8 = r6.P(r7, r0)
            if (r8 != r1) goto L_0x005f
            goto L_0x0080
        L_0x005f:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
        L_0x0061:
            r1 = r8
            goto L_0x0080
        L_0x0063:
            r4 = 0
            long r7 = r7.b
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 < 0) goto L_0x0077
            r0.label = r3
            java.lang.Object r8 = r6.K(r7, r0)
            if (r8 != r1) goto L_0x0074
            goto L_0x0080
        L_0x0074:
            android.graphics.Bitmap r8 = (android.graphics.Bitmap) r8
            goto L_0x0061
        L_0x0077:
            com.oplus.aiunit.vision.j59 r6 = com.oplus.aiunit.vision.j59.INSTANCE
            java.lang.String r7 = "GifSynthesisViewModel"
            r8 = 0
            com.oplus.aiunit.vision.kg8.u(r7, r8, r6, r3)
            goto L_0x0061
        L_0x0080:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.D(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel, com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$b, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:97:0x020d */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:99:0x0229 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v11, types: [kotlinx.coroutines.Deferred] */
    /* JADX WARNING: Removed duplicated region for block: B:106:0x023f  */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0032  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0094  */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009b A[Catch: all -> 0x020d, TRY_LEAVE, TryCatch #10 {all -> 0x020d, blocks: (B:30:0x0095, B:33:0x009b, B:38:0x00a8, B:55:0x00e5, B:79:0x01b4, B:80:0x01b6, B:77:0x0193, B:78:0x019a), top: B:118:0x0095 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final java.lang.Object E(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r18, com.oplus.aiunit.vision.qlc r19, kotlin.coroutines.Continuation r20) {
        /*
        // Method dump skipped, instructions count: 586
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.E(com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel, com.oplus.aiunit.vision.qlc, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void F(GifSynthesisViewModel gifSynthesisViewModel, fue fue) {
        gifSynthesisViewModel.getClass();
        Job unused = BuildersKt__Builders_commonKt.launch$default(gifSynthesisViewModel, Dispatchers.getIO(), null, new w59(gifSynthesisViewModel, fue, null), 2, null);
    }

    public static final Object H(GifSynthesisViewModel gifSynthesisViewModel, qlc qlc, GifContentSizeType gifContentSizeType, GifContentType gifContentType, Continuation continuation) {
        gifSynthesisViewModel.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        gifSynthesisViewModel.M().b(qlc, gifContentSizeType.getLoadType$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease(), gifContentType, new k(cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public static final void I(GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, List list, Integer num, Function1 function1) {
        gifSynthesisViewModel.getClass();
        int size = list.size();
        if (size > 50 || size < 2) {
            kg8.i("GifSynthesisViewModel", new c69(size), 2);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        hba<?> N = gifSynthesisViewModel.N();
        Intrinsics.checkNotNull(N, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.gifsynthesis.IGifSynthesisPreviewOperator<com.oplus.gallery.business_lib.model.data.base.Path>");
        N.b(operateMode, list, num, new d69(operateMode, gifSynthesisViewModel, list, function1));
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0021 A[ORIG_RETURN, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x001a A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean U(java.lang.String r1) {
        /*
            int r0 = r1.hashCode()
            switch(r0) {
                case 49: goto L_0x001c;
                case 50: goto L_0x0011;
                case 51: goto L_0x0008;
                default: goto L_0x0007;
            }
        L_0x0007:
            goto L_0x0021
        L_0x0008:
            java.lang.String r0 = "3"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x001a
            goto L_0x0021
        L_0x0011:
            java.lang.String r0 = "2"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L_0x001a
            goto L_0x0021
        L_0x001a:
            r1 = 1
            goto L_0x0022
        L_0x001c:
            java.lang.String r0 = "1"
            r1.equals(r0)
        L_0x0021:
            r1 = 0
        L_0x0022:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.U(java.lang.String):boolean");
    }

    public static Job X(GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, List list, Integer num, CompletableDeferred completableDeferred, Function1 function1, int i2) {
        Integer num2;
        CompletableDeferred completableDeferred2;
        Function1 function12;
        String str;
        if ((i2 & 4) != 0) {
            num2 = 0;
        } else {
            num2 = num;
        }
        if ((i2 & 8) != 0) {
            completableDeferred2 = null;
        } else {
            completableDeferred2 = completableDeferred;
        }
        if ((i2 & 16) != 0) {
            function12 = null;
        } else {
            function12 = function1;
        }
        gifSynthesisViewModel.getClass();
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(list, "oliveThumbnailDataList");
        GifSynthesisDataManager.a aVar = gifSynthesisViewModel.q;
        if (aVar != null) {
            str = aVar.f;
        } else {
            str = null;
        }
        qlc i3 = fwb.i(fue.b(str), false, false);
        if (i3 == null) {
            kg8.s("GifSynthesisViewModel", 5, null, b69.INSTANCE, 4);
            if (function12 != null) {
                function12.invoke(Boolean.FALSE);
            }
            CompletableJob Job$default = JobKt.Job$default((Job) null, 1, (Object) null);
            Job.DefaultImpls.cancel$default((Job) Job$default, (CancellationException) null, 1, (Object) null);
            return Job$default;
        }
        GifSynthesisDataManager.a aVar2 = gifSynthesisViewModel.q;
        if (aVar2 != null) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            aVar2.e = list;
        }
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(gifSynthesisViewModel), tfj.b(Dispatchers.INSTANCE), null, new m(list, completableDeferred2, gifSynthesisViewModel, operateMode, num2, function12, i3, GifContentSizeType.PreviewThumb, null), 2, null);
    }

    public static Job Y(GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, List list, Integer num, x39.c cVar, int i2) {
        Integer num2;
        x39.c cVar2;
        if ((i2 & 4) != 0) {
            num2 = 0;
        } else {
            num2 = num;
        }
        if ((i2 & 8) != 0) {
            cVar2 = null;
        } else {
            cVar2 = cVar;
        }
        gifSynthesisViewModel.getClass();
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(list, "paths");
        return BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(gifSynthesisViewModel), tfj.b(Dispatchers.INSTANCE), null, new n(list, gifSynthesisViewModel, operateMode, num2, cVar2, new ArrayList(), System.currentTimeMillis(), null), 2, null);
    }

    public final void J() {
        if (!this.y) {
            c0(true, true);
            this.x = true;
            Intrinsics.checkNotNullParameter("1", "type");
            this.f = "1";
            Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), Dispatchers.getIO(), null, new d(this, null), 2, null);
            Deferred deferred = this.v;
            if (deferred != null) {
                Job.DefaultImpls.cancel$default((Job) deferred, (CancellationException) null, 1, (Object) null);
            }
            Deferred deferred2 = this.w;
            if (deferred2 != null) {
                Job.DefaultImpls.cancel$default((Job) deferred2, (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0038  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x006a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object K(long r7, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.f
            if (r0 == 0) goto L_0x0013
            r0 = r9
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$f r0 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.f) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$f r0 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$f
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "GifSynthesisViewModel"
            r5 = 1
            if (r2 == 0) goto L_0x0038
            if (r2 != r5) goto L_0x0030
            java.lang.Object r6 = r0.L$0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r6 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel) r6
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0065
        L_0x0030:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0038:
            kotlin.ResultKt.throwOnFailure(r9)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$a r9 = r6.q
            if (r9 == 0) goto L_0x0042
            java.lang.String r9 = r9.f
            goto L_0x0043
        L_0x0042:
            r9 = r3
        L_0x0043:
            com.oplus.aiunit.vision.fue r9 = com.oplus.aiunit.vision.fue.b(r9)
            r2 = 0
            com.oplus.aiunit.vision.qlc r9 = com.oplus.aiunit.vision.fwb.i(r9, r2, r2)
            if (r9 != 0) goto L_0x0054
            java.lang.String r6 = "[getBitmapResourceFromDisCache] mediaItem is null!"
            com.oplus.aiunit.vision.kg8.o(r4, r6, r3)
            return r3
        L_0x0054:
            com.oplus.aiunit.vision.t3e r2 = r6.r
            if (r2 == 0) goto L_0x006c
            r0.L$0 = r6
            r0.label = r5
            r6 = 14
            android.graphics.Bitmap r9 = r2.a(r9, r7, r6)
            if (r9 != r1) goto L_0x0065
            return r1
        L_0x0065:
            android.graphics.Bitmap r9 = (android.graphics.Bitmap) r9
            if (r9 != 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r3 = r9
            goto L_0x0072
        L_0x006c:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$g r6 = com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.g.INSTANCE
            r7 = 2
            com.oplus.aiunit.vision.kg8.u(r4, r3, r6, r7)
        L_0x0072:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.K(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Bitmap L(GifSynthesisDataManager.b bVar) {
        boolean z;
        String str;
        String fue = bVar.f15274a.toString();
        Intrinsics.checkNotNullExpressionValue(fue, "toString(...)");
        if (fue.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            qlc i2 = fwb.i(bVar.f15274a, false, false);
            if (i2 != null) {
                return O(i2);
            }
            return null;
        }
        long j2 = bVar.b;
        if (j2 < 0) {
            return null;
        }
        GifSynthesisDataManager.a aVar = this.q;
        if (aVar != null) {
            str = aVar.f;
        } else {
            str = null;
        }
        qlc i3 = fwb.i(fue.b(str), false, false);
        if (i3 == null) {
            kg8.o("GifSynthesisViewModel", "[getResourceFromDisCache] mediaItem is null!", null);
            return null;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new i59(objectRef, this, i3, j2, null), 1, null);
        return (Bitmap) objectRef.element;
    }

    public final y09 M() {
        return (y09) this.u.getValue();
    }

    public final hba<?> N() {
        return (hba) this.j.getValue();
    }

    public final Bitmap O(qlc qlc) {
        Bitmap C;
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        sxi b2 = txi.b(vlc.B(qlc));
        rxi rxi = new rxi(14, 0, 0, 0.0f, StorageQuality.NOT_CARE, tjd.f10378a, yu2.g.b, null, false, false, 3886);
        if (b2 != null && (C = w52.C(M().c(b2, rxi), qlc.K(), true)) != null) {
            return C;
        }
        kg8.o("GifSynthesisViewModel", "[getResFromDiskCache] get resource failed!", null);
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0063, code lost:
        if (r1 == null) goto L_0x0065;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object P(com.oplus.aiunit.vision.fue r20, kotlin.coroutines.Continuation<? super android.graphics.Bitmap> r21) {
        /*
            r19 = this;
            r0 = 0
            r1 = r20
            com.oplus.aiunit.vision.qlc r0 = com.oplus.aiunit.vision.fwb.i(r1, r0, r0)
            r1 = 0
            java.lang.String r2 = "GifSynthesisViewModel"
            if (r0 != 0) goto L_0x0012
            java.lang.String r0 = "[getResourceFromDisCache] mediaItem is null!"
            com.oplus.aiunit.vision.kg8.o(r2, r0, r1)
            return r1
        L_0x0012:
            kotlinx.coroutines.CancellableContinuationImpl r3 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r21)
            r5 = 1
            r3.<init>(r4, r5)
            r3.initCancellability()
            com.oplus.aiunit.vision.qlc r4 = com.oplus.aiunit.vision.vlc.B(r0)
            com.oplus.aiunit.vision.sxi r4 = com.oplus.aiunit.vision.txi.b(r4)
            com.oplus.aiunit.vision.yu2$g r13 = com.oplus.aiunit.vision.yu2.g.b
            com.oplus.aiunit.vision.tjd r12 = com.oplus.aiunit.vision.tjd.f10378a
            com.oplus.gallery.framework.abilities.caching.StorageQuality r11 = com.oplus.gallery.framework.abilities.caching.StorageQuality.NOT_CARE
            com.oplus.aiunit.vision.rxi r15 = new com.oplus.aiunit.vision.rxi
            r7 = 14
            r8 = 0
            r9 = 0
            r10 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r18 = 3886(0xf2e, float:5.445E-42)
            r6 = r15
            r1 = r15
            r15 = r16
            r16 = r17
            r17 = r18
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            if (r4 == 0) goto L_0x0065
            com.oplus.aiunit.vision.y09 r6 = r19.M()
            android.graphics.Bitmap r1 = r6.c(r4, r1)
            if (r1 == 0) goto L_0x0062
            int r0 = r0.K()
            android.graphics.Bitmap r0 = com.oplus.aiunit.vision.w52.C(r1, r0, r5)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r0)
            r3.resumeWith(r0)
            goto L_0x0063
        L_0x0062:
            r1 = 0
        L_0x0063:
            if (r1 != 0) goto L_0x0074
        L_0x0065:
            java.lang.String r0 = "[getResourceFromDisCache] get resource failed!"
            r1 = 0
            com.oplus.aiunit.vision.kg8.o(r2, r0, r1)
            java.lang.Object r0 = kotlin.Result.m99constructorimpl(r1)
            r3.resumeWith(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
        L_0x0074:
            java.lang.Object r0 = r3.getResult()
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r0 != r1) goto L_0x0081
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r21)
        L_0x0081:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.P(com.oplus.aiunit.vision.fue, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0083  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object S(android.util.Size r7, kotlin.coroutines.Continuation<? super kotlin.Unit> r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.h
            if (r0 == 0) goto L_0x0013
            r0 = r8
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$h r0 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.h) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$h r0 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$h
            r0.<init>(r6, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L_0x0043
            if (r2 == r4) goto L_0x0036
            if (r2 != r3) goto L_0x002e
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x00ac
        L_0x002e:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x0036:
            java.lang.Object r6 = r0.L$1
            r7 = r6
            android.util.Size r7 = (android.util.Size) r7
            java.lang.Object r6 = r0.L$0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r6 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel) r6
            kotlin.ResultKt.throwOnFailure(r8)
            goto L_0x0079
        L_0x0043:
            kotlin.ResultKt.throwOnFailure(r8)
            androidx.lifecycle.MutableLiveData<java.util.List<com.oplus.aiunit.vision.fue>> r8 = r6.m
            java.lang.Object r8 = r8.getValue()
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L_0x0079
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.h r2 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.h
            r2.<init>(r6, r8, r7, r5)
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r2)
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.conflate(r8)
            kotlinx.coroutines.Dispatchers r2 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r2 = com.oplus.aiunit.vision.tfj.b(r2)
            kotlinx.coroutines.flow.Flow r8 = kotlinx.coroutines.flow.FlowKt.flowOn(r8, r2)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$i r2 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$i
            r2.<init>(r6)
            r0.L$0 = r6
            r0.L$1 = r7
            r0.label = r4
            java.lang.Object r8 = r8.collect(r2, r0)
            if (r8 != r1) goto L_0x0079
            return r1
        L_0x0079:
            androidx.lifecycle.MutableLiveData<java.util.List<com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager$b>> r8 = r6.n
            java.lang.Object r8 = r8.getValue()
            java.util.List r8 = (java.util.List) r8
            if (r8 == 0) goto L_0x00ac
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.i r2 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.i
            r2.<init>(r6, r8, r7, r5)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.callbackFlow(r2)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.conflate(r7)
            kotlinx.coroutines.Dispatchers r8 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.CoroutineDispatcher r8 = com.oplus.aiunit.vision.tfj.b(r8)
            kotlinx.coroutines.flow.Flow r7 = kotlinx.coroutines.flow.FlowKt.flowOn(r7, r8)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$j r8 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$j
            r8.<init>(r6)
            r0.L$0 = r5
            r0.L$1 = r5
            r0.label = r3
            java.lang.Object r6 = r7.collect(r8, r0)
            if (r6 != r1) goto L_0x00ac
            return r1
        L_0x00ac:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.S(android.util.Size, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARNING: Removed duplicated region for block: B:10:0x002b  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x004e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object T(com.oplus.aiunit.vision.qlc r20, kotlinx.coroutines.CompletableDeferred<java.lang.Boolean> r21, kotlin.coroutines.Continuation<? super kotlin.Unit> r22) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r22
            boolean r3 = r2 instanceof com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.k
            if (r3 == 0) goto L_0x0019
            r3 = r2
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$k r3 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.k) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$k r3 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$k
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r5 = r3.label
            java.lang.String r6 = "getFilePath(...)"
            r7 = 1
            if (r5 == 0) goto L_0x004e
            if (r5 != r7) goto L_0x0046
            java.lang.Object r0 = r3.L$3
            com.oplus.aiunit.vision.npd r0 = (com.oplus.aiunit.vision.npd) r0
            java.lang.Object r1 = r3.L$2
            kotlinx.coroutines.CompletableDeferred r1 = (kotlinx.coroutines.CompletableDeferred) r1
            java.lang.Object r4 = r3.L$1
            com.oplus.aiunit.vision.qlc r4 = (com.oplus.aiunit.vision.qlc) r4
            java.lang.Object r3 = r3.L$0
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel r3 = (com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel) r3
            kotlin.ResultKt.throwOnFailure(r2)
            r2 = r0
            r9 = r1
            r0 = r3
            r1 = r4
            goto L_0x00b5
        L_0x0046:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L_0x004e:
            kotlin.ResultKt.throwOnFailure(r2)
            java.lang.String r2 = r20.w()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r6)
            java.lang.String r5 = "filePath"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            com.oplus.aiunit.vision.xod r5 = new com.oplus.aiunit.vision.xod
            com.oplus.aiunit.vision.tv7 r8 = new com.oplus.aiunit.vision.tv7
            r8.<init>(r2)
            r5.<init>(r8)
            com.oplus.aiunit.vision.npd r2 = r5.b()
            if (r2 == 0) goto L_0x00c8
            com.oplus.aiunit.vision.i0d r5 = r2.h
            if (r5 == 0) goto L_0x0096
            long r9 = r5.b
            long r11 = r5.c
            java.lang.Long r8 = r5.e
            r13 = 0
            if (r8 == 0) goto L_0x0080
            long r15 = r8.longValue()
            goto L_0x0081
        L_0x0080:
            r15 = r13
        L_0x0081:
            java.lang.Long r5 = r5.f
            if (r5 == 0) goto L_0x0089
            long r13 = r5.longValue()
        L_0x0089:
            r17 = r13
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$b r5 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$b
            r8 = r5
            r13 = r15
            r15 = r17
            r8.<init>(r9, r11, r13, r15)
            r0.t = r5
        L_0x0096:
            kotlinx.coroutines.Dispatchers r5 = kotlinx.coroutines.Dispatchers.INSTANCE
            kotlinx.coroutines.ExecutorCoroutineDispatcher r5 = com.oplus.aiunit.vision.tfj.e(r5)
            com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$l r8 = new com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$l
            r9 = 0
            r8.<init>(r0, r1, r2, r9)
            r3.L$0 = r0
            r3.L$1 = r1
            r9 = r21
            r3.L$2 = r9
            r3.L$3 = r2
            r3.label = r7
            java.lang.Object r3 = kotlinx.coroutines.BuildersKt.withContext(r5, r8, r3)
            if (r3 != r4) goto L_0x00b5
            return r4
        L_0x00b5:
            com.oplus.aiunit.vision.t3e r3 = new com.oplus.aiunit.vision.t3e
            java.lang.String r1 = r1.w()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r6)
            com.oplus.aiunit.vision.i0d r2 = r2.h
            com.oplus.aiunit.vision.r6e r2 = r0.s
            r3.<init>(r1, r2)
            r0.r = r3
            goto L_0x00ca
        L_0x00c8:
            r9 = r21
        L_0x00ca:
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r7)
            r9.complete(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel.T(com.oplus.aiunit.vision.qlc, kotlinx.coroutines.CompletableDeferred, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void V(Bitmap bitmap) {
        if (!Intrinsics.areEqual(bitmap, this.i)) {
            Bitmap bitmap2 = this.i;
            if (bitmap2 != null) {
                bitmap2.recycle();
            }
            this.i = bitmap;
        }
    }

    public final Object W(qlc qlc, long j2, GifContentSizeType gifContentSizeType, GifContentType gifContentType, t3e t3e, CompletableDeferred<Boolean> completableDeferred, Continuation<? super Bitmap> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        M().a(qlc, j2, gifContentSizeType.getLoadType$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease(), gifContentType, t3e, new q(completableDeferred, cancellableContinuationImpl));
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void Z(OperateMode operateMode, ClipRatio clipRatio) {
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(clipRatio, "clipRatio");
        N().d(operateMode, clipRatio, new r(this, operateMode));
    }

    public final void a0(OperateMode operateMode, float f2) {
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        N().e(operateMode, RangesKt.coerceIn(f2, 0.2f, 1.5f), new s(this));
    }

    public final void b0(OperateMode operateMode, PlayOrder playOrder) {
        Intrinsics.checkNotNullParameter(operateMode, RequestParamConstant.RSP_KEY_MODE);
        Intrinsics.checkNotNullParameter(playOrder, "order");
        N().c(operateMode, playOrder, new t(this));
    }

    public final void c0(boolean z, boolean z2) {
        N().a(new u(this, z2), z);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final String getTag() {
        return "GifSynthesisViewModel";
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        ArrayList arrayList;
        c0(false, false);
        ArrayList arrayList2 = null;
        V(null);
        M().release();
        N().clear();
        Bitmap value = this.l.getValue();
        if (value != null) {
            value.recycle();
        }
        List<fue> value2 = this.m.getValue();
        if (value2 instanceof ArrayList) {
            arrayList = (ArrayList) value2;
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            arrayList.clear();
        }
        List<GifSynthesisDataManager.b> value3 = this.n.getValue();
        if (value3 instanceof ArrayList) {
            arrayList2 = (ArrayList) value3;
        }
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        kg8.i("GifSynthesisViewModel", m.INSTANCE, 2);
        super.onCleared();
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onPause() {
        super.onPause();
        kg8.i("GifSynthesisViewModel", n.INSTANCE, 2);
        c0(false, false);
    }

    @Override // com.oplus.gallery.business_lib.viewmodel.base.BaseViewModel
    public final void onResume() {
        super.onResume();
        kg8.i("GifSynthesisViewModel", new o(this), 2);
        if (this.h && !this.e) {
            c0(true, false);
        }
    }
}
