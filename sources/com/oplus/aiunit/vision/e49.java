package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.RelativeLayout;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.dka;
import com.oplus.aiunit.vision.h6i;
import com.oplus.aiunit.vision.mtb;
import com.oplus.aiunit.vision.yu2;
import com.oplus.gallery.basebiz.R$plurals;
import com.oplus.gallery.basebiz.R$string;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.template.editor.widget.EditorLinearListView;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.foundation.util.media.MediaStoreScannerHelper;
import com.oplus.gallery.framework.abilities.caching.StorageQuality;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.photoeditor.R$array;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.base.PhotoEditorView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ClipRatio;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewUIController$initTabView$1;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.PlayOrder;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.common.GifSynthesisDataManager;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.ui.GifSynthesisPreviewView;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: GifSynthesisPreviewUIController.kt */
/* loaded from: classes10.dex */
public final class e49 extends zm6 {
    public static final int S = R$id.picture_gif_synthesis_id_clip;
    public GifSynthesisPreviewUIController$initTabView$1 C;
    public ArrayList<sl6> D;
    public r86 E;
    public GifSynthesisPreviewView F;
    public boolean G;
    public GifSynthesisViewModel H;
    public final Lazy O;
    public final Lazy P = LazyKt.lazy(new a(this));
    public final Lazy Q = LazyKt.lazy(new j(this));
    public za3 R;

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<mtb> {
        final /* synthetic */ e49 this$0;

        /* compiled from: GifSynthesisPreviewUIController.kt */
        /* renamed from: com.oplus.aiunit.vision.e49$a$a */
        /* loaded from: classes10.dex */
        public static final class C0159a extends Lambda implements Function0<Unit> {
            final /* synthetic */ e49 this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0159a(e49 e49) {
                super(0);
                this.this$0 = e49;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                mtb mtb = (mtb) this.this$0.P.getValue();
                if (mtb.f()) {
                    mtb.b();
                }
                zd6 zd6 = this.this$0.p;
                Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewState");
                ((x39) zd6).n(null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(e49 e49) {
            super(0);
            this.this$0 = e49;
        }

        public static final boolean invoke$lambda$0(e49 e49, DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            Intrinsics.checkNotNullParameter(e49, "this$0");
            Intrinsics.checkNotNullParameter(keyEvent, NotificationCompat.CATEGORY_EVENT);
            if (i != 4 || keyEvent.getAction() != 1) {
                return false;
            }
            mtb mtb = (mtb) e49.P.getValue();
            if (mtb.f()) {
                mtb.b();
            }
            zd6 zd6 = e49.p;
            Intrinsics.checkNotNull(zd6, "null cannot be cast to non-null type com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewState");
            ((x39) zd6).n(null);
            return false;
        }

        @Override // kotlin.jvm.functions.Function0
        public final mtb invoke() {
            e49 e49 = this.this$0;
            int i = e49.S;
            Context context = e49.c;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1020749144(...)");
            mtb.a aVar = new mtb.a(context, false);
            aVar.e = (String) this.this$0.O.getValue();
            aVar.e(false);
            aVar.h(new d49(this.this$0));
            mtb mtb = new mtb(aVar, aVar.e);
            e49 e492 = this.this$0;
            mtb.k();
            Window e = mtb.e();
            if (e != null) {
                e.setNavigationBarColor(0);
            }
            bi5.a(mtb.b, new C0159a(e492));
            return mtb;
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<String> {
        final /* synthetic */ q8h $context;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(q8h q8h) {
            super(0);
            this.$context = q8h;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string = this.$context.r0().getString(R$string.common_msg_loading);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(e49 e49) {
            super(1);
            this.this$0 = e49;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            za3 za3 = this.this$0.R;
            if (za3 != null) {
                kg8.e("ChooseSaveSizeDialog", "updateDialogIfNeed", null);
                vnb vnb = za3.e;
                if (vnb != null) {
                    vnb.m();
                }
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<List<? extends fue>, Unit> {
        final /* synthetic */ GifSynthesisViewModel $this_apply;
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(e49 e49, GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = e49;
            this.$this_apply = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
            invoke((List<fue>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<fue> list) {
            GifSynthesisPreviewView gifSynthesisPreviewView;
            if (!list.isEmpty() && (gifSynthesisPreviewView = this.this$0.F) != null) {
                int i = GifSynthesisPreviewView.l;
                gifSynthesisPreviewView.c((int) this.$this_apply.g.getWidth(), (int) this.$this_apply.g.getHeight(), false);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<List<? extends GifSynthesisDataManager.b>, Unit> {
        final /* synthetic */ GifSynthesisViewModel $this_apply;
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(e49 e49, GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = e49;
            this.$this_apply = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends GifSynthesisDataManager.b> list) {
            invoke((List<GifSynthesisDataManager.b>) list);
            return Unit.INSTANCE;
        }

        public final void invoke(List<GifSynthesisDataManager.b> list) {
            GifSynthesisPreviewView gifSynthesisPreviewView;
            if (!list.isEmpty() && (gifSynthesisPreviewView = this.this$0.F) != null) {
                int i = GifSynthesisPreviewView.l;
                gifSynthesisPreviewView.c((int) this.$this_apply.g.getWidth(), (int) this.$this_apply.g.getHeight(), false);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Bitmap, Unit> {
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(e49 e49) {
            super(1);
            this.this$0 = e49;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bitmap bitmap) {
            invoke(bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(Bitmap bitmap) {
            GifSynthesisDataManager gifSynthesisDataManager;
            mtb mtb = (mtb) this.this$0.P.getValue();
            if (mtb.f()) {
                mtb.b();
            }
            e49 e49 = this.this$0;
            if (!e49.G) {
                e49.G = true;
                r86 r86 = e49.E;
                if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null || gifSynthesisDataManager.e <= 0)) {
                    Resources resources = e49.d.r0().getResources();
                    int i = R$plurals.gif_synthesis_enter_success_hint_image_error_count_tip;
                    int i2 = gifSynthesisDataManager.e;
                    String quantityString = resources.getQuantityString(i, i2, Integer.valueOf(i2));
                    Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                    kim.f(quantityString);
                }
            }
            GifSynthesisPreviewView gifSynthesisPreviewView = this.this$0.F;
            if (gifSynthesisPreviewView != null) {
                Intrinsics.checkNotNull(bitmap);
                gifSynthesisPreviewView.setPreviewContent$pictureeditorpage_opporealmeDeviceallDomesticApilevelallRelease(bitmap);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<OperateMode, Unit> {
        final /* synthetic */ GifSynthesisViewModel $this_apply;
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(e49 e49, GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = e49;
            this.$this_apply = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OperateMode operateMode) {
            invoke(operateMode);
            return Unit.INSTANCE;
        }

        public final void invoke(OperateMode operateMode) {
            GifSynthesisPreviewView gifSynthesisPreviewView = this.this$0.F;
            if (gifSynthesisPreviewView != null) {
                Intrinsics.checkNotNull(operateMode);
                gifSynthesisPreviewView.d(operateMode, this.$this_apply.c);
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class h extends Lambda implements Function1<GifSynthesisViewModel.a, Unit> {
        final /* synthetic */ GifSynthesisViewModel $this_apply;
        final /* synthetic */ e49 this$0;

        /* compiled from: GifSynthesisPreviewUIController.kt */
        @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewUIController$onViewCreated$1$5$1", f = "GifSynthesisPreviewUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nGifSynthesisPreviewUIController.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GifSynthesisPreviewUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/GifSynthesisPreviewUIController$onViewCreated$1$5$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,445:1\n37#2,2:446\n*S KotlinDebug\n*F\n+ 1 GifSynthesisPreviewUIController.kt\ncom/oplus/gallery/pictureeditorpage/app/gifsynthesis/GifSynthesisPreviewUIController$onViewCreated$1$5$1\n*L\n230#1:446,2\n*E\n"})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ GifSynthesisViewModel.a $it;
            final /* synthetic */ GifSynthesisViewModel $this_apply;
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ e49 this$0;

            /* compiled from: GifSynthesisPreviewUIController.kt */
            @DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.GifSynthesisPreviewUIController$onViewCreated$1$5$1$1$1$1", f = "GifSynthesisPreviewUIController.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.oplus.aiunit.vision.e49$h$a$a */
            /* loaded from: classes10.dex */
            public static final class C0160a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ Bitmap $bitmap;
                final /* synthetic */ Uri $uri;
                int label;
                final /* synthetic */ e49 this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0160a(e49 e49, Uri uri, Bitmap bitmap, Continuation<? super C0160a> continuation) {
                    super(2, continuation);
                    this.this$0 = e49;
                    this.$uri = uri;
                    this.$bitmap = bitmap;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0160a(this.this$0, this.$uri, this.$bitmap, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    x39 x39;
                    GifSynthesisDataManager gifSynthesisDataManager;
                    boolean z;
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        e49 e49 = this.this$0;
                        int i = e49.S;
                        e49.B0(false);
                        kim.g(com.oplus.gallery.photoeditor.R$string.picture_gif_synthesis_save_succeed);
                        zd6 zd6 = this.this$0.p;
                        fue fue = null;
                        if (zd6 instanceof x39) {
                            x39 = (x39) zd6;
                        } else {
                            x39 = null;
                        }
                        if (x39 != null) {
                            Uri uri = this.$uri;
                            Bitmap bitmap = this.$bitmap;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intent intent = new Intent();
                            intent.setDataAndType(uri, VideoUtils.IMAGE_UNSPECIFIED);
                            fue c = j45.c(uri, intent.getType());
                            if (c != null) {
                                fue = j45.e(c);
                            }
                            r86 r86 = x39.b;
                            if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null)) {
                                Intrinsics.checkNotNull(r86);
                                GifSynthesisDataManager.a aVar = gifSynthesisDataManager.f;
                                int i2 = aVar.f15273a;
                                if (i2 == 1) {
                                    r86.p0 = false;
                                    x39.W(uri, false);
                                } else if (i2 == 2) {
                                    String str = aVar.b;
                                    fue fue2 = t1l.T0;
                                    if (Intrinsics.areEqual(fue2.toString(), str) || Intrinsics.areEqual(b2l.a(fue2, "FilterLocal").toString(), str) || Intrinsics.areEqual(t1l.u0.toString(), str) || Intrinsics.areEqual(t1l.v0.toString(), str)) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    boolean areEqual = Intrinsics.areEqual(t1l.G1.toString(), str);
                                    boolean areEqual2 = Intrinsics.areEqual(y1l.b.toString(), str);
                                    if (z || areEqual || areEqual2) {
                                        r86.p0 = false;
                                        x39.W(uri, true);
                                    }
                                }
                                r86.A(uri, c, fue, bitmap);
                                r86.p0 = true;
                                x39.U();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((C0160a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* compiled from: GifSynthesisPreviewUIController.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                public static final b INSTANCE = new b();

                public b() {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[scanFileByMediaStore] failed. uri is null";
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(e49 e49, GifSynthesisViewModel.a aVar, GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = e49;
                this.$it = aVar;
                this.$this_apply = gifSynthesisViewModel;
            }

            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Throwable, kotlin.coroutines.Continuation, com.oplus.aiunit.vision.k5a] */
            public static final void invokeSuspend$lambda$2(CoroutineScope coroutineScope, GifSynthesisViewModel gifSynthesisViewModel, e49 e49, Map map) {
                Bitmap bitmap;
                StorageQuality storageQuality;
                GalleryApplication galleryApplication;
                AutoCloseable autoCloseable;
                pxa a2;
                if (map != null) {
                    boolean z = false;
                    e01.f().c((Uri[]) map.values().toArray(new Uri[0]));
                    Uri uri = (Uri) CollectionsKt.firstOrNull(map.values());
                    th = 0;
                    if (uri == null) {
                        kg8.s("GifSynthesisPreviewUIController", 3, th, b.INSTANCE, 4);
                        return;
                    }
                    gifSynthesisViewModel.getClass();
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    Intent intent = new Intent();
                    intent.setDataAndType(uri, VideoUtils.IMAGE_UNSPECIFIED);
                    fue c = j45.c(uri, intent.getType());
                    if (c == null) {
                        kg8.i("GifSynthesisViewModel", z59.INSTANCE, 2);
                    } else {
                        qlc i = fwb.i(c, false, false);
                        if (i == null) {
                            kg8.i("GifSynthesisViewModel", y59.INSTANCE, 2);
                        } else {
                            sxi b2 = txi.b(vlc.B(i));
                            if (b2 == null) {
                                kg8.P("GifSynthesisViewModel", th, new a69(i), 2);
                            } else {
                                if (t0d.f(i.H()) || qf0.d(i)) {
                                    z = true;
                                }
                                int b3 = m6m.b();
                                yu2.f fVar = yu2.f.b;
                                tjd tjd = tjd.f10378a;
                                if (z) {
                                    storageQuality = StorageQuality.LOSSLESS;
                                } else {
                                    storageQuality = StorageQuality.NOT_CARE;
                                }
                                rxi rxi = new rxi(b3, 0, 0, 0.0f, storageQuality, tjd, fVar, null, false, false, 3886);
                                Context applicationContext = gifSynthesisViewModel.getContext().getApplicationContext();
                                if (applicationContext instanceof GalleryApplication) {
                                    galleryApplication = (GalleryApplication) applicationContext;
                                } else {
                                    galleryApplication = th;
                                }
                                if (galleryApplication != null) {
                                    autoCloseable = galleryApplication.a(dka.class);
                                } else {
                                    autoCloseable = th;
                                }
                                try {
                                    dka dka = (dka) autoCloseable;
                                    if (dka == null || (a2 = dka.a.a(dka, b2, rxi, th, 8)) == null) {
                                        bitmap = th;
                                    } else {
                                        bitmap = (Bitmap) a2.f8733a;
                                    }
                                    int i2 = e49.S;
                                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(e49.d.r0()), Dispatchers.getMain(), null, new C0160a(e49, uri, bitmap, th), 2, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } finally {
                                        AutoCloseableKt.closeFinally(autoCloseable, th);
                                    }
                                }
                            }
                        }
                    }
                    bitmap = th;
                    int i2 = e49.S;
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(e49.d.r0()), Dispatchers.getMain(), null, new C0160a(e49, uri, bitmap, th), 2, null);
                }
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.this$0, this.$it, this.$this_apply, continuation);
                aVar.L$0 = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    e49 e49 = this.this$0;
                    int i = e49.S;
                    MediaStoreScannerHelper.d(e49.c, new String[]{((GifSynthesisViewModel.a.C0986a) this.$it).f15284a}, new h49((CoroutineScope) this.L$0, this.$this_apply, e49));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(e49 e49, GifSynthesisViewModel gifSynthesisViewModel) {
            super(1);
            this.this$0 = e49;
            this.$this_apply = gifSynthesisViewModel;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(GifSynthesisViewModel.a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(GifSynthesisViewModel.a aVar) {
            if (Intrinsics.areEqual(aVar, GifSynthesisViewModel.a.d.f15287a)) {
                e49 e49 = this.this$0;
                int i = e49.S;
                e49.B0(true);
            } else if (aVar instanceof GifSynthesisViewModel.a.C0986a) {
                e49 e492 = this.this$0;
                int i2 = e49.S;
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(e492.d.r0()), Dispatchers.getIO(), null, new a(this.this$0, aVar, this.$this_apply, null), 2, null);
                e49.D0(this.this$0, "1");
            } else if (aVar instanceof GifSynthesisViewModel.a.c) {
                e49 e493 = this.this$0;
                int i3 = e49.S;
                if (e493.A0().f()) {
                    this.this$0.A0().o((int) (((GifSynthesisViewModel.a.c) aVar).f15286a * ((double) 1000)));
                }
            } else if (aVar instanceof GifSynthesisViewModel.a.b) {
                e49 e494 = this.this$0;
                int i4 = e49.S;
                e494.B0(false);
                e494.A0().o(0);
                kim.g(com.oplus.gallery.photoeditor.R$string.picture_gif_synthesis_save_failed);
                GifSynthesisViewModel.a.b bVar = (GifSynthesisViewModel.a.b) aVar;
                this.this$0.C0("0", Integer.valueOf(bVar.f15285a), bVar.b);
            } else if (Intrinsics.areEqual(aVar, GifSynthesisViewModel.a.e.f15288a)) {
                e49 e495 = this.this$0;
                int i5 = e49.S;
                e495.B0(false);
                e495.A0().o(0);
                kim.g(com.oplus.gallery.photoeditor.R$string.picture_gif_synthesis_save_failed);
                e49.D0(this.this$0, "2");
            }
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class i implements Observer, FunctionAdapter {

        /* renamed from: a */
        public final /* synthetic */ Function1 f3535a;

        public i(Function1 function1) {
            Intrinsics.checkNotNullParameter(function1, "function");
            this.f3535a = function1;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof Observer) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.f3535a, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f3535a;
        }

        public final int hashCode() {
            return this.f3535a.hashCode();
        }

        @Override // androidx.lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f3535a.invoke(obj);
        }
    }

    /* compiled from: GifSynthesisPreviewUIController.kt */
    /* loaded from: classes10.dex */
    public static final class j extends Lambda implements Function0<h6i> {
        final /* synthetic */ e49 this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(e49 e49) {
            super(0);
            this.this$0 = e49;
        }

        public static final void invoke$lambda$0(e49 e49, DialogInterface dialogInterface, int i) {
            GifSynthesisDataManager gifSynthesisDataManager;
            GifSynthesisViewModel b;
            Intrinsics.checkNotNullParameter(e49, "this$0");
            r86 r86 = e49.E;
            if (!(r86 == null || (gifSynthesisDataManager = r86.H) == null || (b = gifSynthesisDataManager.b()) == null)) {
                b.J();
            }
            e49.A0().o(0);
            dialogInterface.dismiss();
        }

        @Override // kotlin.jvm.functions.Function0
        public final h6i invoke() {
            e49 e49 = this.this$0;
            int i = e49.S;
            Context context = e49.c;
            Intrinsics.checkNotNullExpressionValue(context, "access$getMContext$p$s-1020749144(...)");
            h6i.a aVar = new h6i.a(context, true);
            aVar.f8573a.setPositiveButton(R$string.common_cancel, (DialogInterface.OnClickListener) new c4b(this.this$0, 2));
            aVar.e = 1000;
            aVar.i(com.oplus.gallery.pictureeditorpage.R$string.picture_gif_synthesis_saving_as_gif);
            aVar.e(false);
            return aVar.a();
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e49(q8h q8h, ViewGroup viewGroup, zd6 zd6) {
        super(q8h, viewGroup, zd6);
        Intrinsics.checkNotNullParameter(q8h, "context");
        this.O = LazyKt.lazy(new b(q8h));
        this.b = CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R$id.toolbar_layout), Integer.valueOf(R$id.gif_synthesis_preview_horizontal_list)});
    }

    public static /* synthetic */ void D0(e49 e49, String str) {
        e49.C0(str, 1, "");
    }

    public final h6i A0() {
        return (h6i) this.Q.getValue();
    }

    public final void B0(boolean z) {
        if (z) {
            if (!A0().f()) {
                A0().k();
            }
        } else if (A0().f()) {
            A0().b();
        }
    }

    public final void C0(String str, Integer num, String str2) {
        GifSynthesisViewModel gifSynthesisViewModel = this.H;
        if (gifSynthesisViewModel != null) {
            String str3 = gifSynthesisViewModel.f;
            ClipRatio clipRatio = gifSynthesisViewModel.c;
            float f2 = gifSynthesisViewModel.b;
            PlayOrder playOrder = gifSynthesisViewModel.d;
            Intrinsics.checkNotNullParameter(clipRatio, MapBundleKey.OfflineMapKey.OFFLINE_RATION);
            Intrinsics.checkNotNullParameter(playOrder, "playOrder");
            ynm.c(kom.b, "2006025013", "2006025", null, false, new f59(str3, clipRatio, f2, playOrder, str, num, str2), 12);
        }
    }

    @Override // com.oplus.aiunit.vision.zm6, com.oplus.aiunit.vision.pe6
    public final int U(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.picture3d_gif_synthesis_preview_toolbar_landscape;
        }
        return R$layout.picture3d_gif_synthesis_preview_toolbar;
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final boolean X() {
        return false;
    }

    @Override // com.oplus.aiunit.vision.pe6, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        boolean z;
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        za3 za3 = this.R;
        boolean z2 = false;
        if (za3 != null) {
            vnb vnb = za3.e;
            if (vnb == null || !vnb.f()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                z2 = true;
            }
        }
        if (z2) {
            com.oplus.gallery.foundation.uikit.responsiveui.b.a(pd6.f8441a, new c(this));
        }
    }

    @Override // com.oplus.aiunit.vision.pe6
    public final void e0() {
        x39 x39;
        r86 r86;
        GifSynthesisViewModel gifSynthesisViewModel;
        GifSynthesisDataManager gifSynthesisDataManager;
        GifSynthesisDataManager gifSynthesisDataManager2;
        zd6 zd6 = this.p;
        GifSynthesisPreviewUIController$initTabView$1 gifSynthesisPreviewUIController$initTabView$1 = null;
        if (zd6 instanceof x39) {
            x39 = (x39) zd6;
        } else {
            x39 = null;
        }
        if (x39 != null) {
            r86 = x39.b;
        } else {
            r86 = null;
        }
        this.E = r86;
        if (r86 == null || (gifSynthesisDataManager2 = r86.H) == null) {
            gifSynthesisViewModel = null;
        } else {
            gifSynthesisViewModel = gifSynthesisDataManager2.b();
        }
        this.H = gifSynthesisViewModel;
        kg8.G(3, "GifSynthesisPreviewUIController", "initData, current is GifSynthesisPreviewUIController");
        PhotoEditorView photoEditorView = zd6.c;
        photoEditorView.Y = true;
        photoEditorView.t();
        Context context = this.c;
        Intrinsics.checkNotNullExpressionValue(context, "mContext");
        GifSynthesisPreviewView gifSynthesisPreviewView = new GifSynthesisPreviewView(context);
        this.F = gifSynthesisPreviewView;
        this.i.addView(gifSynthesisPreviewView, new RelativeLayout.LayoutParams(-1, -1));
        EditorLinearListView editorLinearListView = (EditorLinearListView) this.g.findViewById(R$id.gif_synthesis_preview_horizontal_list);
        this.o = editorLinearListView;
        if (editorLinearListView != null) {
            editorLinearListView.setOverScrollEnable(false);
        }
        EditorLinearListView editorLinearListView2 = this.o;
        if (editorLinearListView2 != null) {
            editorLinearListView2.setHorizontalFlingFriction(4.0f);
        }
        ArrayList<sl6> p = kw6.p(context, R$array.picture_gif_synthesis_preview_state_id_array, R$array.picture_gif_synthesis_preview_state_icon_array, R$array.picture_gif_synthesis_preview_state_text_array, R$array.picture_gif_synthesis_preview_state_item_id_array);
        this.D = p;
        this.C = new GifSynthesisPreviewUIController$initTabView$1(context, p);
        ArrayList<sl6> arrayList = this.D;
        if (arrayList == null) {
            Intrinsics.throwUninitializedPropertyAccessException("itemData");
            arrayList = null;
        }
        r86 r862 = this.E;
        if (!(r862 == null || (gifSynthesisDataManager = r862.H) == null)) {
            Iterator<sl6> it = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                sl6 next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                sl6 sl6 = next;
                int i2 = gifSynthesisDataManager.f.f15273a;
                if (i2 == 0 || i2 == 1 || i2 == 2) {
                    if (sl6.getViewId() == S) {
                        it.remove();
                    }
                }
            }
        }
        GifSynthesisPreviewUIController$initTabView$1 gifSynthesisPreviewUIController$initTabView$12 = this.C;
        if (gifSynthesisPreviewUIController$initTabView$12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            gifSynthesisPreviewUIController$initTabView$12 = null;
        }
        gifSynthesisPreviewUIController$initTabView$12.f = new c49(this);
        EditorLinearListView editorLinearListView3 = this.o;
        if (editorLinearListView3 != null) {
            GifSynthesisPreviewUIController$initTabView$1 gifSynthesisPreviewUIController$initTabView$13 = this.C;
            if (gifSynthesisPreviewUIController$initTabView$13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("menuAdapter");
            } else {
                gifSynthesisPreviewUIController$initTabView$1 = gifSynthesisPreviewUIController$initTabView$13;
            }
            editorLinearListView3.setAdapter(gifSynthesisPreviewUIController$initTabView$1);
        }
        EditorLinearListView editorLinearListView4 = this.o;
        if (editorLinearListView4 != null) {
            editorLinearListView4.setOnForbiddenTouchListener(this);
        }
        Lazy lazy = this.P;
        if (!((mtb) lazy.getValue()).f()) {
            ((mtb) lazy.getValue()).k();
        }
        GifSynthesisViewModel gifSynthesisViewModel2 = this.H;
        if (gifSynthesisViewModel2 != null) {
            MutableLiveData<List<fue>> mutableLiveData = gifSynthesisViewModel2.m;
            q8h q8h = this.d;
            mutableLiveData.observe(q8h.r0(), new i(new d(this, gifSynthesisViewModel2)));
            gifSynthesisViewModel2.n.observe(q8h.r0(), new i(new e(this, gifSynthesisViewModel2)));
            gifSynthesisViewModel2.l.observe(q8h.r0(), new i(new f(this)));
            gifSynthesisViewModel2.k.observe(q8h.r0(), new i(new g(this, gifSynthesisViewModel2)));
            gifSynthesisViewModel2.o.observe(q8h.r0(), new i(new h(this, gifSynthesisViewModel2)));
        }
    }

    @Override // com.oplus.aiunit.vision.zm6
    public final EditorLinearListView z0() {
        EditorLinearListView editorLinearListView = this.o;
        Intrinsics.checkNotNullExpressionValue(editorLinearListView, "mListView");
        return editorLinearListView;
    }
}
