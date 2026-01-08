package com.oplus.aiunit.vision;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorSpace;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import androidx.annotation.WorkerThread;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace;
import com.oplus.aiuint.open.bestface.plugin.GroupPhotoFeature;
import com.oplus.aiunit.vision.ebi;
import com.oplus.aiunit.vision.na1;
import com.oplus.aiunit.vision.re8;
import com.oplus.aiunit.vision.vn6;
import com.oplus.gallery.foundation.opengl.transform.AABBBox;
import com.oplus.gallery.foundation.opengl.transform.CompoundMatrixProxy;
import com.oplus.gallery.foundation.opengl.transform.Pose;
import com.oplus.gallery.framework.app.GalleryApplication;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: GroupPhotoSheet.kt */
@SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 5 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 6 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,1821:1\n1#2:1822\n1855#3,2:1823\n1855#3,2:1825\n1855#3,2:1827\n1855#3,2:1835\n50#4:1829\n29#4:1830\n81#5:1831\n215#6,2:1832\n215#6:1834\n216#6:1837\n215#6,2:1838\n*S KotlinDebug\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet\n*L\n779#1:1823,2\n1214#1:1825,2\n1253#1:1827,2\n1776#1:1835,2\n1408#1:1829\n1408#1:1830\n1408#1:1831\n1765#1:1832,2\n1772#1:1834\n1772#1:1837\n1802#1:1838,2\n*E\n"})
/* loaded from: classes10.dex */
public final class re9 extends ljk {
    public int B;
    public int C;
    public final nc9 G;
    public yyl H;
    public yyl O;
    public yyl P;
    public ykh R;
    public final String U;
    public final String V;
    public Job W;
    public long X;
    public List<Rect> Y;
    public Integer Z;
    public og8 a0;
    public final a b0;
    public nba c0;
    public boolean d0;
    public final Lazy e0;
    public s3j r;
    public s3j s;
    public boolean u;
    public boolean t = true;
    public final Lazy v = LazyKt.lazy(new i(this));
    public final Lazy w = LazyKt.lazy(new c(this));
    public final Lazy x = LazyKt.lazy(new t(this));
    public final Lazy y = LazyKt.lazy(new q(this));
    public final Lazy z = LazyKt.lazy(new v(this));
    public final Lazy A = LazyKt.lazy(new u(this));
    public final ArrayList D = new ArrayList();
    public final ArrayList E = new ArrayList();
    public final nc9 F = new nc9(-1, -1);
    public final ConcurrentHashMap Q = new ConcurrentHashMap();
    public final LinkedHashMap S = new LinkedHashMap();
    public final LinkedHashMap T = new LinkedHashMap();

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a extends vn6.f {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ re9 f9395a;

        /* compiled from: GroupPhotoSheet.kt */
        /* renamed from: com.oplus.aiunit.vision.re9$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0427a extends Lambda implements Function0<Unit> {
            final /* synthetic */ re9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0427a(re9 re9) {
                super(0);
                this.this$0 = re9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                Bitmap m0 = this.this$0.m0();
                re9 re9 = this.this$0;
                re9.getClass();
                kg8.c("GroupPhotoSheet", 3, new qf9(m0));
                Uri uri = re9.e.b.t;
                lba i0 = re9.i0();
                if (i0 != null) {
                    Intrinsics.checkNotNull(uri);
                    i0.X0(uri, true, m0, 0, re9.c0, (xkh) re9.e0.getValue());
                }
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<Unit> {
            final /* synthetic */ re9 this$0;

            /* compiled from: GroupPhotoSheet.kt */
            /* renamed from: com.oplus.aiunit.vision.re9$a$b$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0428a extends Lambda implements Function0<String> {
                public static final C0428a INSTANCE = new C0428a();

                public C0428a() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[onPreEffectTextureChanged] taskStack is empty, nothing will be done...";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(re9 re9) {
                super(0);
                this.this$0 = re9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                ni6 l0 = this.this$0.l0();
                if (l0 != null) {
                    Stack<Runnable> stack = l0.x;
                    if (stack.isEmpty()) {
                        kg8.H("GroupPhotoSheet", 3, C0428a.INSTANCE);
                    } else {
                        stack.pop().run();
                    }
                }
            }
        }

        /* compiled from: GroupPhotoSheet.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$effectTextureListener$1$onPreEffectTextureChanged$4", f = "GroupPhotoSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ re9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(re9 re9, Continuation<? super c> continuation) {
                super(2, continuation);
                this.this$0 = re9;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new c(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                qlc qlc;
                Object obj2;
                Unit unit;
                ic9 k0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    ni6 l0 = this.this$0.l0();
                    if (l0 != null) {
                        re9 X = l0.X();
                        if (X == null || (k0 = X.k0()) == null) {
                            qlc = null;
                        } else {
                            qlc = k0.b;
                        }
                        if (qlc != null) {
                            int F = qlc.F();
                            if (F <= 0) {
                                kg8.s("EditorGroupPhotoState", 3, null, ri6.INSTANCE, 4);
                            } else {
                                try {
                                    Result.Companion companion = Result.Companion;
                                    ebi.a aVar = new ebi.a();
                                    aVar.f6623a = 0;
                                    aVar.b = 0;
                                    aVar.f = new String[]{"quality_score"};
                                    aVar.g = "media_id = " + F;
                                    aVar.m = new e93();
                                    Cursor cursor = (Cursor) new ebi(aVar).a();
                                    if (cursor != null) {
                                        Intrinsics.checkNotNull(cursor);
                                        Cursor cursor2 = cursor;
                                        Cursor cursor3 = cursor2;
                                        while (cursor3.moveToNext()) {
                                            int columnIndex = cursor3.getColumnIndex("quality_score");
                                            if (columnIndex >= 0) {
                                                l0.H = Float.valueOf(cursor3.getFloat(columnIndex));
                                                kg8.c("EditorGroupPhotoState", 5, new si6(l0));
                                            } else {
                                                kg8.H("EditorGroupPhotoState", 5, ti6.INSTANCE);
                                            }
                                        }
                                        Unit unit2 = Unit.INSTANCE;
                                        CloseableKt.closeFinally(cursor2, null);
                                        unit = Unit.INSTANCE;
                                    } else {
                                        unit = null;
                                    }
                                    obj2 = Result.m99constructorimpl(unit);
                                } catch (Throwable th) {
                                    Result.Companion companion2 = Result.Companion;
                                    obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
                                }
                                if (Result.m102exceptionOrNullimpl(obj2) != null) {
                                    kg8.s("EditorGroupPhotoState", 3, null, new ui6(F), 4);
                                }
                            }
                        } else {
                            kg8.s("EditorGroupPhotoState", 3, null, vi6.INSTANCE, 4);
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((c) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        public a(re9 re9) {
            this.f9395a = re9;
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.e
        public final void c(yyl yyl) {
            yyl yyl2 = this.f9395a.P;
            if (yyl2 != null) {
                yyl2.i();
            }
        }

        @Override // com.oplus.aiunit.vision.vn6.f, com.oplus.aiunit.vision.vn6.d
        public final void d(yyl yyl) {
            Unit unit;
            Unit unit2;
            boolean z;
            Unit unit3;
            Bitmap bitmap;
            lba i0;
            nc9 f3;
            re9 re9 = this.f9395a;
            Uri h0 = re9.h0();
            nc9 nc9 = re9.F;
            if (!(h0 == null || (i0 = re9.i0()) == null || (f3 = i0.f3(h0)) == null)) {
                nc9.d(f3);
                re9.G.d(f3);
            }
            re9.r0();
            lba i02 = re9.i0();
            if (i02 != null) {
                Uri h02 = re9.h0();
                if (h02 != null) {
                    ic9 k0 = re9.k0();
                    LinkedHashMap linkedHashMap = re9.S;
                    if (!(k0 == null || (bitmap = k0.e) == null)) {
                        linkedHashMap.put(re9.g0(nc9), bitmap);
                    }
                    if (nc9.f7534a == -1 && nc9.b == -1) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        kg8.c("GroupPhotoSheet", 3, new ef9(re9));
                    } else {
                        boolean b2 = nc9.b();
                        String str = re9.U;
                        if (b2) {
                            Bitmap f0 = i02.f0(h02);
                            if (f0 == null) {
                                kg8.H("GroupPhotoSheet", 3, new ff9(re9, h02));
                            } else {
                                linkedHashMap.put(str, f0);
                                unit2 = Unit.INSTANCE;
                            }
                        } else {
                            if (nc9.c()) {
                                Bitmap o4 = i02.o4(h02);
                                if (o4 == null) {
                                    kg8.H("GroupPhotoSheet", 3, new gf9(re9, h02));
                                } else {
                                    linkedHashMap.put(str, o4);
                                }
                            } else {
                                Bitmap o42 = i02.o4(h02);
                                if (o42 != null) {
                                    linkedHashMap.put(re9.V, o42);
                                    unit3 = Unit.INSTANCE;
                                } else {
                                    unit3 = null;
                                }
                                if (unit3 == null) {
                                    kg8.H("GroupPhotoSheet", 3, new hf9(re9));
                                }
                            }
                            unit2 = Unit.INSTANCE;
                        }
                    }
                    fw4.g(tfj.b(Dispatchers.INSTANCE), new C0427a(re9), 1);
                    fw4.d(new b(re9));
                    Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new c(re9, null), 3, null);
                }
                unit2 = null;
                if (unit2 == null) {
                    kg8.H("GroupPhotoSheet", 3, if9.INSTANCE);
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                kg8.H("GroupPhotoSheet", 3, jf9.INSTANCE);
            }
            fw4.g(tfj.b(Dispatchers.INSTANCE), new C0427a(re9), 1);
            fw4.d(new b(re9));
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, null, null, new c(re9, null), 3, null);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function1<yyl, Unit> {
        final /* synthetic */ nc9 $optState;
        final /* synthetic */ re9 this$0;

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ nc9 $optState;
            final /* synthetic */ re9 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(re9 re9, nc9 nc9) {
                super(0);
                this.this$0 = re9;
                this.$optState = nc9;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[updateTextureByOptimizationState] texture has been updated. postTexture=" + this.this$0.O + ", state=" + this.$optState + FilenameUtils.EXTENSION_SEPARATOR;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(re9 re9, nc9 nc9) {
            super(1);
            this.this$0 = re9;
            this.$optState = nc9;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(yyl yyl) {
            invoke(yyl);
            return Unit.INSTANCE;
        }

        public final void invoke(yyl yyl) {
            Intrinsics.checkNotNullParameter(yyl, "rotatedTexture");
            re9 re9 = this.this$0;
            yyl yyl2 = re9.O;
            yyl yyl3 = re9.P;
            if (yyl3 != null) {
                yyl3.i();
            }
            re9.P = yyl2;
            re9 re92 = this.this$0;
            re92.O = yyl;
            re92.c.s(yyl);
            re9 re93 = this.this$0;
            vn6.g gVar = re93.c.b;
            gVar.e = re93.H;
            gVar.f = re93.O;
            kg8.c("GroupPhotoSheet", 3, new a(re93, this.$optState));
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<ensureTextureValid> isOptimizeTextureInvalid=true, set optimizedFaceSRTexture null.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function0<String> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            qlc qlc;
            ic9 k0 = this.this$0.k0();
            if (k0 == null || (qlc = k0.b) == null) {
                return null;
            }
            return qlc.w();
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.b(new StringBuilder("[getOriginalBitmap] bitmap found in the cache! originalBmp="), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.b(new StringBuilder("[getOriginalBitmap] file has optimized, bitmap found in the FE-subImg! originalBmp="), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $it;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Bitmap bitmap) {
            super(0);
            this.$it = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return lg2.b(new StringBuilder("[getOriginalBitmap] bitmap found in the FE-mainImg! originalBmp="), this.$it, FilenameUtils.EXTENSION_SEPARATOR);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function0<String> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[getOriginalBitmap] original bitmap cannot be found in anywhere. check that plz.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function0<String> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<getPostTextureBitmap> postEffectBitmap cant be found! return null. postTexture maybe black!";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$groupPhotoAbility$2\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,1821:1\n29#2:1822\n81#3:1823\n*S KotlinDebug\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$groupPhotoAbility$2\n*L\n146#1:1822\n146#1:1823\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<lba> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final lba invoke() {
            Context t = this.this$0.t();
            Intrinsics.checkNotNullExpressionValue(t, "access$getContext(...)");
            Context applicationContext = t.getApplicationContext();
            AutoCloseable autoCloseable = null;
            GalleryApplication galleryApplication = applicationContext instanceof GalleryApplication ? (GalleryApplication) applicationContext : null;
            if (galleryApplication != null) {
                autoCloseable = galleryApplication.a(lba.class);
            }
            return (lba) autoCloseable;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<String> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> optimized image has already cached. update texture directly.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<String> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> cluster result is null return errorCode=1!";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<String> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> mainFrame has no close face, return EXPRESSION_OPT_ERROR_NO_CLOSE_FACE";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function0<String> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> resultList is empty, return EXPRESSION_OPT_ERROR_NO_OPEN_FACE";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$launchExpressionOptimize$6$1", f = "GroupPhotoSheet.kt", i = {}, l = {792}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$launchExpressionOptimize$6$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1821:1\n1#2:1822\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class n extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ s3j $callback;
        final /* synthetic */ boolean $hasFaceResolution;
        final /* synthetic */ Bitmap $originalBitmap;
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(re9 re9, Uri uri, Bitmap bitmap, boolean z, s3j s3j, Continuation<? super n> continuation) {
            super(2, continuation);
            this.this$0 = re9;
            this.$uri = uri;
            this.$originalBitmap = bitmap;
            this.$hasFaceResolution = z;
            this.$callback = s3j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new n(this.this$0, this.$uri, this.$originalBitmap, this.$hasFaceResolution, this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            lba i0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Context t = this.this$0.t();
                if (!(t == null || (i0 = this.this$0.i0()) == null)) {
                    i0.t1(t);
                }
                lba i02 = this.this$0.i0();
                if (i02 != null) {
                    Uri uri = this.$uri;
                    Intrinsics.checkNotNullExpressionValue(uri, "$uri");
                    Bitmap bitmap = this.$originalBitmap;
                    boolean z = this.$hasFaceResolution;
                    re9 re9 = this.this$0;
                    ConcurrentHashMap concurrentHashMap = re9.Q;
                    ykh ykh = re9.R;
                    s3j s3j = this.$callback;
                    og8 og8 = new og8();
                    re9 re92 = this.this$0;
                    og8 og82 = re92.a0;
                    if (og82 != null) {
                        og82.f8034a = true;
                    }
                    re92.a0 = og8;
                    Unit unit = Unit.INSTANCE;
                    this.label = 1;
                    if (i02.S3(uri, bitmap, z, concurrentHashMap, ykh, s3j, og8) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((n) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<String> {
        public static final o INSTANCE = new o();

        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> bitmap is null, skip optimize.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function0<String> {
        public static final p INSTANCE = new p();

        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<launchExpressionOptimize> contentUri is null, try to use editablePhotoPage.imageUri.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<String> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            qlc qlc;
            ic9 k0 = this.this$0.k0();
            if (k0 == null || (qlc = k0.b) == null) {
                return null;
            }
            return qlc.H();
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    @SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$onCreate$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1821:1\n1#2:1822\n*E\n"})
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<Unit> {
        final /* synthetic */ re9 this$0;

        /* compiled from: GroupPhotoSheet.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $allFrameCnt;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i) {
                super(0);
                this.$allFrameCnt = i;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onCreate] allFrameCnt=" + this.$allFrameCnt;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        /* JADX WARNING: Removed duplicated region for block: B:19:0x0077  */
        /* JADX WARNING: Removed duplicated region for block: B:27:0x00a8  */
        /* JADX WARNING: Removed duplicated region for block: B:30:0x00c3  */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x00df  */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x00ef  */
        /* JADX WARNING: Removed duplicated region for block: B:37:0x00f4  */
        /* JADX WARNING: Removed duplicated region for block: B:38:0x00f7  */
        /* JADX WARNING: Removed duplicated region for block: B:41:0x00fc  */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 261
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.r.invoke():void");
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<a> {
        final /* synthetic */ re9 this$0;

        /* compiled from: GroupPhotoSheet.kt */
        @SourceDebugExtension({"SMAP\nGroupPhotoSheet.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$preHandleCallback$2$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1821:1\n1855#2,2:1822\n*S KotlinDebug\n*F\n+ 1 GroupPhotoSheet.kt\ncom/oplus/gallery/pictureeditorpage/app/groupphoto/GroupPhotoSheet$preHandleCallback$2$1\n*L\n369#1:1822,2\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a implements xkh {

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ re9 f9396a;

            /* compiled from: GroupPhotoSheet.kt */
            @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.groupphoto.GroupPhotoSheet$preHandleCallback$2$1$extraFrameDecodedFinished$1", f = "GroupPhotoSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.re9$s$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0429a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ long $decodeTime;
                final /* synthetic */ Bitmap $resultBitmap;
                final /* synthetic */ int $resultCode;
                int label;
                final /* synthetic */ re9 this$0;

                /* compiled from: GroupPhotoSheet.kt */
                /* renamed from: com.oplus.aiunit.vision.re9$s$a$a$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0430a extends Lambda implements Function0<String> {
                    public static final C0430a INSTANCE = new C0430a();

                    public C0430a() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[extraFrameDecodedFinished] extraFrame decode failed!";
                    }
                }

                /* compiled from: GroupPhotoSheet.kt */
                /* renamed from: com.oplus.aiunit.vision.re9$s$a$a$b */
                /* loaded from: classes10.dex */
                public static final class b extends Lambda implements Function0<String> {
                    public static final b INSTANCE = new b();

                    public b() {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[extraFrameDecodedFinished] Called after onDestroyed!";
                    }
                }

                /* compiled from: GroupPhotoSheet.kt */
                /* renamed from: com.oplus.aiunit.vision.re9$s$a$a$c */
                /* loaded from: classes10.dex */
                public static final class c extends Lambda implements Function0<String> {
                    final /* synthetic */ Bitmap $resultBitmap;
                    final /* synthetic */ int $resultCode;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public c(int i, Bitmap bitmap) {
                        super(0);
                        this.$resultCode = i;
                        this.$resultBitmap = bitmap;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return "[extraFrameDecodedFinished] resultCode=" + this.$resultCode + ", bitmap=" + this.$resultBitmap;
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0429a(int i, re9 re9, long j, Bitmap bitmap, Continuation<? super C0429a> continuation) {
                    super(2, continuation);
                    this.$resultCode = i;
                    this.this$0 = re9;
                    this.$decodeTime = j;
                    this.$resultBitmap = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0429a(this.$resultCode, this.this$0, this.$decodeTime, this.$resultBitmap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        if (this.$resultCode < 0) {
                            kg8.H("GroupPhotoSheet", 3, C0430a.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        re9 re9 = this.this$0;
                        if (re9.d0) {
                            kg8.H("GroupPhotoSheet", 3, b.INSTANCE);
                            return Unit.INSTANCE;
                        }
                        re9.D.add(Boxing.boxLong(this.$decodeTime));
                        kg8.c("GroupPhotoSheet", 3, new c(this.$resultCode, this.$resultBitmap));
                        Bitmap bitmap = this.$resultBitmap;
                        if (bitmap != null) {
                            this.this$0.Q.put(String.valueOf(this.$resultCode), bitmap);
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0429a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: GroupPhotoSheet.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ int $resultCode;
                final /* synthetic */ int $size;
                final /* synthetic */ re9 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(int i, int i2, re9 re9) {
                    super(0);
                    this.$resultCode = i;
                    this.$size = i2;
                    this.this$0 = re9;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[faceClusterFinished] resultCode=");
                    sb.append(this.$resultCode);
                    sb.append(", resultSize=");
                    sb.append(this.$size);
                    sb.append(" cost time=");
                    long j = this.this$0.X;
                    kg8 kg8 = kg8.f6299a;
                    return wr3.a(j, sb);
                }
            }

            /* compiled from: GroupPhotoSheet.kt */
            /* loaded from: classes10.dex */
            public static final class c extends Lambda implements Function0<String> {
                final /* synthetic */ Ref.BooleanRef $hasBestFace;
                final /* synthetic */ int $resultCode;
                final /* synthetic */ int $size;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public c(int i, int i2, Ref.BooleanRef booleanRef) {
                    super(0);
                    this.$resultCode = i;
                    this.$size = i2;
                    this.$hasBestFace = booleanRef;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[faceClusterFinished] resultCode=" + this.$resultCode + ", resultSize=" + this.$size + ", hasBestFace=" + this.$hasBestFace.element;
                }
            }

            /* compiled from: GroupPhotoSheet.kt */
            /* loaded from: classes10.dex */
            public static final class d extends Lambda implements Function0<Unit> {
                final /* synthetic */ int $size;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public d(int i) {
                    super(0);
                    this.$size = i;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    kim.d("人脸聚类完成的结果回调 size=" + this.$size);
                }
            }

            /* compiled from: GroupPhotoSheet.kt */
            /* loaded from: classes10.dex */
            public static final class e extends Lambda implements Function0<Unit> {
                final /* synthetic */ ykh $faceClusterResult;
                final /* synthetic */ String $reason;
                final /* synthetic */ re9 this$0;
                final /* synthetic */ a this$1;

                /* compiled from: GroupPhotoSheet.kt */
                /* renamed from: com.oplus.aiunit.vision.re9$s$a$e$a  reason: collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final class C0431a extends Lambda implements Function0<String> {
                    final /* synthetic */ String $reason;

                    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                    public C0431a(String str) {
                        super(0);
                        this.$reason = str;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final String invoke() {
                        return q15.a(new StringBuilder("[faceClusterFinished] cluster failed! expressionOpt will not be done! reason=["), this.$reason, ']');
                    }
                }

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public e(re9 re9, ykh ykh, a aVar, String str) {
                    super(0);
                    this.this$0 = re9;
                    this.$faceClusterResult = ykh;
                    this.this$1 = aVar;
                    this.$reason = str;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    ni6 l0;
                    Stack<Runnable> stack;
                    Runnable pop;
                    Stack<Runnable> stack2;
                    re9 re9 = this.this$0;
                    boolean z = false;
                    re9.t = false;
                    ni6 l02 = re9.l0();
                    if (l02 != null) {
                        l02.h.g.removeCallbacks(l02.O);
                    }
                    ykh ykh = this.$faceClusterResult;
                    if (ykh != null) {
                        re9 re92 = this.this$0;
                        re92.R = ykh;
                        ni6 l03 = re92.l0();
                        if (!(l03 == null || (stack2 = l03.y) == null || !(!stack2.isEmpty()))) {
                            z = true;
                        }
                        if (z && (l0 = re92.l0()) != null && (stack = l0.y) != null && (pop = stack.pop()) != null) {
                            pop.run();
                            return;
                        }
                        return;
                    }
                    kg8.H("GroupPhotoSheet", 3, new C0431a(this.$reason));
                }
            }

            public a(re9 re9) {
                this.f9396a = re9;
            }

            @Override // com.oplus.aiunit.vision.xkh
            public final void a(int i, ykh ykh, String str) {
                int i2;
                List<GroupPhotoFeature> list;
                List<GroupPhotoFeature> list2;
                boolean z = false;
                if (ykh == null || (list2 = ykh.f12589a) == null) {
                    i2 = 0;
                } else {
                    i2 = list2.size();
                }
                re9 re9 = this.f9396a;
                kg8.c("GroupPhotoSheet", 3, new b(i, i2, re9));
                if (bi8.f2380a) {
                    z = ((Boolean) ci8.L0.getValue()).booleanValue();
                }
                if (z) {
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    if (!(ykh == null || (list = ykh.f12589a) == null)) {
                        for (GroupPhotoFeature groupPhotoFeature : list) {
                            if (groupPhotoFeature.getBestFaceFeature() != null) {
                                booleanRef.element = true;
                            }
                        }
                    }
                    kg8.c("GroupPhotoSheet", 3, new c(i, i2, booleanRef));
                    fw4.b(y41.f12395a, new d(i2));
                }
                re9.getClass();
                fw4.d(new e(re9, ykh, this, str));
            }

            @Override // com.oplus.aiunit.vision.xkh
            public final void b(long j, int i, Bitmap bitmap) {
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0429a(i, this.f9396a, j, bitmap, null), 2, null);
            }

            @Override // com.oplus.aiunit.vision.xkh
            public final void c(int i, int i2, long j) {
                kg8.c("GroupPhotoSheet", 3, new af9(i, i2));
                re9 re9 = this.f9396a;
                re9.E.add(Long.valueOf(j));
                if (i == 0 && i2 > 0) {
                    re9.u = true;
                    re9.B = i2;
                }
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final a invoke() {
            return new a(this.this$0);
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function0<Integer> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            qlc qlc;
            ic9 k0 = this.this$0.k0();
            return Integer.valueOf((k0 == null || (qlc = k0.b) == null) ? 0 : qlc.K());
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function0<ColorSpace> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final ColorSpace invoke() {
            ColorSpace colorSpace;
            ic9 k0 = this.this$0.k0();
            if (k0 != null && (colorSpace = k0.c) != null) {
                return colorSpace;
            }
            ColorSpace colorSpace2 = ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
            Intrinsics.checkNotNullExpressionValue(colorSpace2, "get(...)");
            return colorSpace2;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class v extends Lambda implements Function0<fue> {
        final /* synthetic */ re9 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public v(re9 re9) {
            super(0);
            this.this$0 = re9;
        }

        @Override // kotlin.jvm.functions.Function0
        public final fue invoke() {
            qlc qlc;
            ic9 k0 = this.this$0.k0();
            if (k0 == null || (qlc = k0.b) == null) {
                return null;
            }
            return qlc.b;
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<String> {
        public static final w INSTANCE = new w();

        public w() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextureByOptimizationState] inputBitmap is recycled, check what happened. Texture update skip.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function0<String> {
        public static final x INSTANCE = new x();

        public x() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextureByOptimizationState] inputBitmap is null, check your Stack. Texture wont update!";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function0<String> {
        public static final y INSTANCE = new y();

        public y() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextureByOptimizationState] nothing changed and postTexture is still valid. skip.";
        }
    }

    /* compiled from: GroupPhotoSheet.kt */
    /* loaded from: classes10.dex */
    public static final class z extends Lambda implements Function0<String> {
        public static final z INSTANCE = new z();

        public z() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateTextureByOptimizationState] sheet is not active now. update skip!";
        }
    }

    public re9() {
        int i2;
        int i3 = 1;
        nc9 nc9 = new nc9(-1, -1);
        this.G = nc9;
        Intrinsics.checkNotNullParameter(nc9, "origin");
        int i4 = nc9.f7534a;
        int i5 = nc9.b;
        i4 = i4 == 1 ? 0 : i4;
        i5 = i5 == 1 ? 0 : i5;
        Unit unit = Unit.INSTANCE;
        StringBuilder sb = new StringBuilder();
        if (i4 == 1) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        sb.append(i2);
        sb.append(i5 != 1 ? 0 : i3);
        this.U = sb.toString();
        Intrinsics.checkNotNullParameter(nc9, "origin");
        this.V = "10";
        this.Y = new ArrayList();
        this.b0 = new a(this);
        this.e0 = LazyKt.lazy(new s(this));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r12v13, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r12v15, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r12v18, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, android.graphics.Bitmap] */
    /* JADX WARNING: Unknown variable types count: 2 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.pbj a0(com.oplus.aiunit.vision.re9 r12, com.oplus.aiunit.vision.nc9 r13) {
        /*
            java.util.LinkedHashMap r0 = r12.S
            java.lang.String r1 = r12.U
            java.lang.Object r1 = r0.get(r1)
            android.graphics.Bitmap r1 = (android.graphics.Bitmap) r1
            r2 = 4
            r3 = 3
            java.lang.String r4 = "GroupPhotoSheet"
            r5 = 0
            if (r1 != 0) goto L_0x0018
            com.oplus.aiunit.vision.qe9 r12 = com.oplus.aiunit.vision.qe9.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r4, r3, r5, r12, r2)
            goto L_0x00cf
        L_0x0018:
            java.lang.String r6 = g0(r13)
            java.lang.Object r6 = r0.get(r6)
            android.graphics.Bitmap r6 = (android.graphics.Bitmap) r6
            if (r6 != 0) goto L_0x002b
            com.oplus.aiunit.vision.pe9 r12 = com.oplus.aiunit.vision.pe9.INSTANCE
            com.oplus.aiunit.vision.kg8.s(r4, r3, r5, r12, r2)
            goto L_0x00cf
        L_0x002b:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef
            r2.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r7 = new kotlin.jvm.internal.Ref$ObjectRef
            r7.<init>()
            boolean r8 = r13.a()
            r9 = -1
            r10 = 1
            r11 = 0
            if (r8 == 0) goto L_0x0088
            boolean r12 = r13.c()
            if (r12 == 0) goto L_0x007f
            java.lang.String r12 = "origin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r12)
            int r12 = r13.f7534a
            int r8 = r13.b
            if (r12 == 0) goto L_0x0054
            if (r12 == r10) goto L_0x0052
            goto L_0x0055
        L_0x0052:
            r9 = r11
            goto L_0x0055
        L_0x0054:
            r9 = r10
        L_0x0055:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            if (r9 != r10) goto L_0x0060
            r9 = r10
            goto L_0x0061
        L_0x0060:
            r9 = r11
        L_0x0061:
            r12.append(r9)
            if (r8 != r10) goto L_0x0067
            goto L_0x0068
        L_0x0067:
            r10 = r11
        L_0x0068:
            r12.append(r10)
            java.lang.String r12 = r12.toString()
            java.lang.Object r12 = r0.get(r12)
            android.graphics.Bitmap r12 = (android.graphics.Bitmap) r12
            if (r12 != 0) goto L_0x007d
            com.oplus.aiunit.vision.oe9 r12 = com.oplus.aiunit.vision.oe9.INSTANCE
            com.oplus.aiunit.vision.kg8.H(r4, r3, r12)
            r12 = r5
        L_0x007d:
            r2.element = r12
        L_0x007f:
            boolean r12 = r13.b()
            if (r12 == 0) goto L_0x00a7
            r7.element = r1
            goto L_0x00a7
        L_0x0088:
            java.lang.String r1 = r12.V
            java.lang.Object r0 = r0.get(r1)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 != 0) goto L_0x00a5
            com.oplus.aiunit.vision.nc9 r1 = r12.G
            int r1 = r1.f7534a
            if (r1 == r9) goto L_0x0099
            goto L_0x009a
        L_0x0099:
            r10 = r11
        L_0x009a:
            if (r10 == 0) goto L_0x00a5
            com.oplus.aiunit.vision.me9 r1 = new com.oplus.aiunit.vision.me9
            r1.<init>(r12)
            r12 = 5
            com.oplus.aiunit.vision.kg8.c(r4, r12, r1)
        L_0x00a5:
            r2.element = r0
        L_0x00a7:
            com.oplus.aiunit.vision.ne9 r12 = new com.oplus.aiunit.vision.ne9
            r12.<init>(r13, r2, r7)
            com.oplus.aiunit.vision.kg8.c(r4, r3, r12)
            com.oplus.aiunit.vision.pbj r12 = new com.oplus.aiunit.vision.pbj
            T r13 = r2.element
            android.graphics.Bitmap r13 = (android.graphics.Bitmap) r13
            if (r13 == 0) goto L_0x00be
            com.oplus.gallery.foundation.codec.CompressQuality r0 = com.oplus.gallery.foundation.codec.CompressQuality.HIGH_QUALITY
            byte[] r13 = com.oplus.aiunit.vision.k77.b(r13, r0)
            goto L_0x00bf
        L_0x00be:
            r13 = r5
        L_0x00bf:
            T r0 = r7.element
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            if (r0 == 0) goto L_0x00cb
            com.oplus.gallery.foundation.codec.CompressQuality r1 = com.oplus.gallery.foundation.codec.CompressQuality.HIGH_QUALITY
            byte[] r5 = com.oplus.aiunit.vision.k77.b(r0, r1)
        L_0x00cb:
            r12.<init>(r6, r13, r5)
            r5 = r12
        L_0x00cf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.a0(com.oplus.aiunit.vision.re9, com.oplus.aiunit.vision.nc9):com.oplus.aiunit.vision.pbj");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r1 == null) goto L_0x002d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.jsn d0(com.oplus.aiunit.vision.re9 r33, com.oplus.aiunit.vision.jsn r34, com.oplus.aiunit.vision.pqn r35) {
        /*
        // Method dump skipped, instructions count: 329
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.d0(com.oplus.aiunit.vision.re9, com.oplus.aiunit.vision.jsn, com.oplus.aiunit.vision.pqn):com.oplus.aiunit.vision.jsn");
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: int : ?: TERNARY(r1v1 int A[REMOVE]) = ((wrap: boolean : 0x0005: INVOKE  (r1v0 boolean A[REMOVE]) = (r2v0 com.oplus.aiunit.vision.nc9) type: VIRTUAL call: com.oplus.aiunit.vision.nc9.c():boolean) == true) ? (1 int) : (0 int)), (wrap: int : ?: TERNARY(r2v3 int A[REMOVE]) = ((wrap: boolean : 0x000c: INVOKE  (r2v1 boolean A[REMOVE]) = (r2v0 com.oplus.aiunit.vision.nc9) type: VIRTUAL call: com.oplus.aiunit.vision.nc9.b():boolean) == true) ? (1 int) : (0 int))] */
    public static String g0(nc9 nc9) {
        StringBuilder sb = new StringBuilder();
        sb.append(nc9.c() ? 1 : 0);
        sb.append(nc9.b() ? 1 : 0);
        return sb.toString();
    }

    public static boolean o0(nc9 nc9, nc9 nc92) {
        if (nc9.c() == nc92.c() && nc9.b() == nc92.b()) {
            return false;
        }
        return true;
    }

    public static boolean p0(yyl yyl) {
        if (yyl.g() || yyl.d != null) {
            return true;
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void F() {
        super.F();
        fw4.g(tfj.b(Dispatchers.INSTANCE), new r(this), 1);
        this.c.a(this.b0);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void G() {
        Object obj;
        Unit unit;
        boolean z2;
        Bitmap dstImg;
        this.d0 = true;
        lba i0 = i0();
        if (i0 != null) {
            i0.E2(true);
        }
        for (Map.Entry entry : this.S.entrySet()) {
            Bitmap bitmap = (Bitmap) entry.getValue();
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        for (Map.Entry entry2 : this.T.entrySet()) {
            zh8 zh8 = (zh8) entry2.getValue();
            if (zh8 instanceof uu8) {
                for (GroupPhotoBestFace groupPhotoBestFace : ((uu8) zh8).f10985a) {
                    Bitmap dstImg2 = groupPhotoBestFace.getDstImg();
                    if (dstImg2 == null || !dstImg2.isRecycled()) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2 && (dstImg = groupPhotoBestFace.getDstImg()) != null) {
                        dstImg.recycle();
                    }
                }
            }
        }
        try {
            Result.Companion companion = Result.Companion;
            nba nba = this.c0;
            if (nba != null) {
                nba.release();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            obj = Result.m99constructorimpl(unit);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.H("GroupPhotoSheet", 3, new bf9(r1));
        }
        this.c0 = null;
        for (Map.Entry entry3 : this.Q.entrySet()) {
            Bitmap bitmap2 = (Bitmap) entry3.getValue();
            if (!bitmap2.isRecycled()) {
                bitmap2.recycle();
            }
        }
        this.r = null;
        this.s = null;
        this.c.m(this.b0);
        lba i02 = i0();
        if (i02 != null) {
            i02.y8();
        }
        super.G();
        ic9 k0 = k0();
        if (k0 != null) {
            Bitmap bitmap3 = k0.f10082a;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            Bitmap bitmap4 = k0.e;
            if (bitmap4 != null) {
                bitmap4.recycle();
            }
            k0.f = null;
        }
        yyl yyl = this.O;
        if (yyl != null) {
            yyl.i();
        }
        yyl yyl2 = this.H;
        if (yyl2 != null) {
            yyl2.i();
        }
        yyl yyl3 = this.P;
        if (yyl3 != null) {
            yyl3.i();
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void P(boolean z2) {
        yyl yyl = this.H;
        if (yyl != null) {
            yyl.i();
        }
        yyl yyl2 = this.O;
        if (yyl2 != null) {
            yyl2.i();
        }
        vn6.g gVar = this.c.b;
        gVar.e = null;
        gVar.f = null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00d2, code lost:
        if (r13.isEmpty() == true) goto L_0x00d6;
     */
    @Override // com.oplus.aiunit.vision.ljk
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int T(com.oplus.aiunit.vision.zd6.b r20) {
        /*
        // Method dump skipped, instructions count: 343
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.T(com.oplus.aiunit.vision.zd6$b):int");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004c, code lost:
        if (r2.isRecycled() == true) goto L_0x0050;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e0(com.oplus.aiunit.vision.zh8 r5, com.oplus.aiunit.vision.nc9 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "faceData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "optState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.LinkedHashMap r4 = r4.T
            java.lang.String r0 = g0(r6)
            java.lang.Object r0 = r4.get(r0)
            com.oplus.aiunit.vision.zh8 r0 = (com.oplus.aiunit.vision.zh8) r0
            if (r0 == 0) goto L_0x005f
            boolean r1 = r0 instanceof com.oplus.aiunit.vision.uu8
            if (r1 == 0) goto L_0x005c
            boolean r1 = r5 instanceof com.oplus.aiunit.vision.uu8
            if (r1 == 0) goto L_0x005c
            com.oplus.aiunit.vision.uu8 r0 = (com.oplus.aiunit.vision.uu8) r0
            r1 = r5
            com.oplus.aiunit.vision.uu8 r1 = (com.oplus.aiunit.vision.uu8) r1
            java.util.List<com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace> r0 = r0.f10985a
            java.util.List<com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace> r1 = r1.f10985a
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r1 != 0) goto L_0x005c
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            java.util.Iterator r0 = r0.iterator()
        L_0x0035:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005c
            java.lang.Object r1 = r0.next()
            com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace r1 = (com.oplus.aiuint.open.bestface.plugin.GroupPhotoBestFace) r1
            android.graphics.Bitmap r2 = r1.getDstImg()
            if (r2 == 0) goto L_0x004f
            boolean r2 = r2.isRecycled()
            r3 = 1
            if (r2 != r3) goto L_0x004f
            goto L_0x0050
        L_0x004f:
            r3 = 0
        L_0x0050:
            if (r3 == 0) goto L_0x0035
            android.graphics.Bitmap r1 = r1.getDstImg()
            if (r1 == 0) goto L_0x0035
            r1.recycle()
            goto L_0x0035
        L_0x005c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            goto L_0x0060
        L_0x005f:
            r0 = 0
        L_0x0060:
            if (r0 != 0) goto L_0x0069
            java.lang.String r6 = g0(r6)
            r4.put(r6, r5)
        L_0x0069:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.e0(com.oplus.aiunit.vision.zh8, com.oplus.aiunit.vision.nc9):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0009, code lost:
        if (p0(r0) == true) goto L_0x000d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void f0() {
        /*
            r3 = this;
            com.oplus.aiunit.vision.yyl r0 = r3.H
            if (r0 == 0) goto L_0x000c
            boolean r0 = p0(r0)
            r1 = 1
            if (r0 != r1) goto L_0x000c
            goto L_0x000d
        L_0x000c:
            r1 = 0
        L_0x000d:
            if (r1 != 0) goto L_0x001d
            com.oplus.aiunit.vision.re9$b r0 = com.oplus.aiunit.vision.re9.b.INSTANCE
            java.lang.String r1 = "GroupPhotoSheet"
            r2 = 3
            com.oplus.aiunit.vision.kg8.H(r1, r2, r0)
            r0 = 0
            r3.H = r0
            r3.r0()
        L_0x001d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.f0():void");
    }

    public final Uri h0() {
        qlc qlc;
        ic9 k0 = k0();
        if (k0 == null || (qlc = k0.b) == null) {
            return null;
        }
        return qlc.e();
    }

    public final lba i0() {
        return (lba) this.v.getValue();
    }

    @WorkerThread
    public final int j0() {
        Uri uri = this.e.b.t;
        if (uri == null) {
            kg8.l("GroupPhotoSheet", 3, "<getGroupPhotoExtraFrameCnt> mAdapter.dataSourcePath is null, return 0.", null);
            return 0;
        }
        lba i0 = i0();
        if (i0 != null) {
            return i0.H1(uri);
        }
        return 0;
    }

    public final ic9 k0() {
        sua sua;
        vn6.g gVar;
        vn6 vn6 = this.c;
        if (vn6 == null || (gVar = vn6.b) == null) {
            sua = null;
        } else {
            sua = gVar.f11340a;
        }
        if (sua instanceof ic9) {
            return (ic9) sua;
        }
        return null;
    }

    public final ni6 l0() {
        zd6 zd6 = this.e;
        if (zd6 instanceof ni6) {
            return (ni6) zd6;
        }
        return null;
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(0 int), (0 int)] */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x009f  */
    /* JADX WARNING: Removed duplicated region for block: B:36:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final android.graphics.Bitmap m0() {
        /*
            r8 = this;
            java.util.LinkedHashMap r0 = r8.S
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r2 = 0
            r1.append(r2)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.Object r0 = r0.get(r1)
            android.graphics.Bitmap r0 = (android.graphics.Bitmap) r0
            r1 = 5
            java.lang.String r2 = "GroupPhotoSheet"
            if (r0 == 0) goto L_0x0027
            com.oplus.aiunit.vision.re9$d r8 = new com.oplus.aiunit.vision.re9$d
            r8.<init>(r0)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r8)
            goto L_0x00a6
        L_0x0027:
            android.net.Uri r0 = r8.h0()
            if (r0 != 0) goto L_0x0033
            com.oplus.aiunit.vision.zd6 r0 = r8.e
            com.oplus.aiunit.vision.r86 r0 = r0.b
            android.net.Uri r0 = r0.t
        L_0x0033:
            r3 = 0
            if (r0 != 0) goto L_0x0037
            goto L_0x009c
        L_0x0037:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.oplus.aiunit.vision.nc9 r4 = r8.F
            boolean r5 = r4.a()
            kotlin.Lazy r6 = r8.A
            java.lang.String r7 = "saveAndUpdateImageState"
            if (r5 == 0) goto L_0x007d
            boolean r5 = r4.b()
            if (r5 == 0) goto L_0x0057
            com.oplus.aiunit.vision.lba r8 = r8.i0()
            if (r8 == 0) goto L_0x0068
            android.graphics.Bitmap r8 = r8.f0(r0)
            goto L_0x0069
        L_0x0057:
            boolean r4 = r4.c()
            if (r4 == 0) goto L_0x0068
            com.oplus.aiunit.vision.lba r8 = r8.i0()
            if (r8 == 0) goto L_0x0068
            android.graphics.Bitmap r8 = r8.o4(r0)
            goto L_0x0069
        L_0x0068:
            r8 = r3
        L_0x0069:
            if (r8 == 0) goto L_0x009c
            java.lang.Object r0 = r6.getValue()
            android.graphics.ColorSpace r0 = (android.graphics.ColorSpace) r0
            com.oplus.aiunit.vision.w52.I(r8, r0, r7)
            com.oplus.aiunit.vision.re9$e r0 = new com.oplus.aiunit.vision.re9$e
            r0.<init>(r8)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
            goto L_0x009a
        L_0x007d:
            com.oplus.aiunit.vision.lba r8 = r8.i0()
            if (r8 == 0) goto L_0x009c
            android.graphics.Bitmap r8 = r8.H4(r0)
            if (r8 == 0) goto L_0x009c
            java.lang.Object r0 = r6.getValue()
            android.graphics.ColorSpace r0 = (android.graphics.ColorSpace) r0
            com.oplus.aiunit.vision.w52.I(r8, r0, r7)
            com.oplus.aiunit.vision.re9$f r0 = new com.oplus.aiunit.vision.re9$f
            r0.<init>(r8)
            com.oplus.aiunit.vision.kg8.c(r2, r1, r0)
        L_0x009a:
            r0 = r8
            goto L_0x009d
        L_0x009c:
            r0 = r3
        L_0x009d:
            if (r0 != 0) goto L_0x00a6
            com.oplus.aiunit.vision.re9$g r8 = com.oplus.aiunit.vision.re9.g.INSTANCE
            r0 = 3
            com.oplus.aiunit.vision.kg8.H(r2, r0, r8)
            r0 = r3
        L_0x00a6:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.re9.m0():android.graphics.Bitmap");
    }

    public final int n0() {
        return ((Number) this.x.getValue()).intValue();
    }

    @WorkerThread
    public final void q0(Function1<? super Boolean, Unit> function1) {
        boolean z2;
        nc9 nc9 = this.G;
        nc9 nc92 = new nc9(nc9);
        boolean z3 = true;
        nc92.b = 1;
        Bitmap bitmap = (Bitmap) this.S.get(g0(nc92));
        if (bitmap != null) {
            kg8.c("GroupPhotoSheet", 3, j.INSTANCE);
            s0(bitmap, nc92);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
                return;
            }
            return;
        }
        if (this.F.b != -1) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            ykh ykh = this.R;
            if (ykh == null) {
                kg8.H("GroupPhotoSheet", 3, k.INSTANCE);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                s3j s3j = this.s;
                if (s3j != null) {
                    s3j.b(1);
                    return;
                }
                return;
            } else if (!this.u) {
                kg8.H("GroupPhotoSheet", 3, l.INSTANCE);
                if (function1 != null) {
                    function1.invoke(Boolean.FALSE);
                }
                s3j s3j2 = this.s;
                if (s3j2 != null) {
                    s3j2.b(4);
                    return;
                }
                return;
            } else {
                List<GroupPhotoFeature> list = ykh.f12589a;
                if (list == null || !list.isEmpty()) {
                    z3 = false;
                }
                if (z3) {
                    kg8.H("GroupPhotoSheet", 3, m.INSTANCE);
                    if (function1 != null) {
                        function1.invoke(Boolean.FALSE);
                    }
                    s3j s3j3 = this.s;
                    if (s3j3 != null) {
                        s3j3.b(0);
                        return;
                    }
                    return;
                }
            }
        }
        Uri h0 = h0();
        if (h0 == null) {
            kg8.H("GroupPhotoSheet", 3, p.INSTANCE);
            h0 = this.e.b.t;
        }
        Bitmap m0 = m0();
        if (m0 == null) {
            kg8.H("GroupPhotoSheet", 3, o.INSTANCE);
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            s3j s3j4 = this.s;
            if (s3j4 != null) {
                s3j4.b(1);
                return;
            }
            return;
        }
        boolean c2 = nc9.c();
        try {
            Result.Companion companion = Result.Companion;
            for (Bitmap bitmap2 : this.Q.values()) {
                if (!bitmap2.isRecycled()) {
                    mk4.a(bitmap2);
                }
            }
            Result.m99constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        s3j s3j5 = this.s;
        if (s3j5 != null) {
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            this.W = BuildersKt__Builders_commonKt.launch$default(new yd9(), null, null, new n(this, h0, m0, c2, s3j5, null), 3, null);
        }
    }

    public final void r0() {
        Bitmap bitmap;
        ic9 k0 = k0();
        if (k0 != null && (bitmap = k0.f10082a) != null) {
            yyl yyl = this.c.b.e;
            if (yyl != null) {
                Intrinsics.checkNotNull(yyl);
                if (!p0(yyl)) {
                    yyl = new yyl(bitmap);
                }
            } else {
                yyl = new yyl(bitmap);
            }
            this.H = yyl;
        }
    }

    public final void s0(Bitmap bitmap, nc9 nc9) {
        Unit unit;
        boolean z2;
        int i2;
        Unit unit2;
        Bitmap bitmap2 = bitmap;
        Intrinsics.checkNotNullParameter(nc9, "optState");
        f0();
        nc9 nc92 = this.G;
        if (bitmap2 == null) {
            unit = null;
        } else if (bitmap.isRecycled()) {
            kg8.H("GroupPhotoSheet", 3, w.INSTANCE);
            ni6 l0 = l0();
            if (l0 != null) {
                l0.f0(nc92);
                return;
            }
            return;
        } else {
            LinkedHashMap linkedHashMap = this.S;
            Bitmap bitmap3 = (Bitmap) linkedHashMap.get(g0(nc9));
            if (bitmap3 != null) {
                if (!Intrinsics.areEqual(bitmap3, bitmap2)) {
                    linkedHashMap.put(g0(nc9), bitmap2);
                    bitmap3.recycle();
                }
                unit2 = Unit.INSTANCE;
            } else {
                unit2 = null;
            }
            if (unit2 == null) {
                linkedHashMap.put(g0(nc9), bitmap2);
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            kg8.H("GroupPhotoSheet", 3, x.INSTANCE);
            ni6 l02 = l0();
            if (l02 != null) {
                l02.f0(nc92);
                return;
            }
            return;
        }
        yyl yyl = this.O;
        boolean z3 = false;
        if (yyl == null || !p0(yyl)) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (z2 && !o0(nc92, nc9)) {
            kg8.c("GroupPhotoSheet", 5, y.INSTANCE);
            ni6 l03 = l0();
            if (l03 != null) {
                l03.f0(nc92);
            }
        } else if (!this.o) {
            kg8.H("GroupPhotoSheet", 3, z.INSTANCE);
            ni6 l04 = l0();
            if (l04 != null) {
                l04.f0(nc92);
            }
        } else {
            mk4.a(bitmap);
            if (bi8.f2380a) {
                z3 = ((Boolean) ci8.L0.getValue()).booleanValue();
            }
            if (z3) {
                Bitmap createBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
                w52.I(createBitmap, bitmap.getColorSpace(), "pasteFace");
                Intrinsics.checkNotNullExpressionValue(createBitmap, "apply(...)");
                Canvas canvas = new Canvas(createBitmap);
                canvas.save();
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
                Paint paint = new Paint();
                int i3 = nc9.f7534a;
                if (i3 == 1 && nc9.b == 1) {
                    i2 = -65536;
                } else if (i3 == 1) {
                    i2 = -16711681;
                } else if (nc9.b == 1) {
                    i2 = -16711936;
                } else {
                    i2 = -1;
                }
                paint.setColor(i2);
                canvas.drawRect(0.0f, 0.0f, 600.0f, 600.0f, paint);
                canvas.restore();
                bitmap2 = createBitmap;
            }
            yyl yyl2 = new yyl(bitmap2);
            int n0 = n0();
            a0 a0Var = new a0(this, nc9);
            if (n0 == 0) {
                a0Var.invoke((a0) yyl2);
            } else {
                RectF rectF = new RectF(0.0f, 0.0f, (float) yyl2.f(), (float) yyl2.d());
                Pose pose = new Pose();
                pose.set(0.0f, 0.0f, 0, 1.0f, 1.0f, 1.0f, 0.0f);
                AABBBox aABBBox = new AABBBox(rectF.left, rectF.top, rectF.right, rectF.bottom);
                CompoundMatrixProxy compoundMatrixProxy = new CompoundMatrixProxy();
                compoundMatrixProxy.translate(0.0f, 0.0f);
                compoundMatrixProxy.rotate((float) n0, rectF.centerX(), rectF.centerY());
                aABBBox.mapByMatrix(compoundMatrixProxy);
                kg8.c("GroupPhotoSheet", 5, new cf9(n0, aABBBox));
                this.c.h.b(new azl(yyl2, compoundMatrixProxy, aABBBox.getOutBound(), pose), new na1.c(a0Var) { // from class: com.oplus.aiunit.vision.zd9

                    /* renamed from: a  reason: collision with root package name */
                    public final /* synthetic */ Function1 f12951a;

                    {
                        this.f12951a = r1;
                    }

                    @Override // com.oplus.aiunit.vision.na1.c
                    public final void a(Object obj) {
                        yyl yyl3 = (yyl) obj;
                        Function1 function1 = this.f12951a;
                        Intrinsics.checkNotNullParameter(function1, "$callback");
                        Intrinsics.checkNotNull(yyl3);
                        function1.invoke(yyl3);
                    }
                });
            }
            nc92.d(nc9);
            ni6 l05 = l0();
            if (l05 != null) {
                l05.f0(nc9);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final Bitmap v() {
        Bitmap C;
        Bitmap bitmap = (Bitmap) this.S.get(g0(this.G));
        if (bitmap != null && (C = w52.C(bitmap, n0(), false)) != null) {
            return C;
        }
        kg8.H("GroupPhotoSheet", 3, h.INSTANCE);
        return null;
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final boolean z() {
        return o0(this.G, this.F);
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void R() {
    }

    @Override // com.oplus.aiunit.vision.ljk
    public final void s(re8.c cVar) {
    }
}
