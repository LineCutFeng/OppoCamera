package com.oplus.gallery.collagepage.viewmodel.guide;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.MediaPlayer;
import android.net.Uri;
import androidx.core.view.GravityCompat;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.ViewModelKt;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l65;
import com.oplus.aiunit.vision.lg2;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.ra4;
import com.oplus.gallery.collagepage.R$raw;
import com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.UnaryOperator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: CollageGuideViewModel.kt */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001:\u0002\u0006\u0007B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/collagepage/viewmodel/guide/CollageGuideViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "Landroid/app/Application;", "app", "<init>", "(Landroid/app/Application;)V", "b", "c", "collagepage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCollageGuideViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CollageGuideViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/guide/CollageGuideViewModel\n+ 2 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n*L\n1#1,216:1\n29#2:217\n81#3:218\n*S KotlinDebug\n*F\n+ 1 CollageGuideViewModel.kt\ncom/oplus/gallery/collagepage/viewmodel/guide/CollageGuideViewModel\n*L\n80#1:217\n80#1:218\n*E\n"})
/* loaded from: classes8.dex */
public final class CollageGuideViewModel extends AndroidViewModel {

    /* renamed from: a  reason: collision with root package name */
    public final MutableStateFlow<b> f13880a = StateFlowKt.MutableStateFlow(new b(0));
    public final AtomicReference<c> b = new AtomicReference<>(new c(false, false));

    /* compiled from: CollageGuideViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.guide.CollageGuideViewModel$1", f = "CollageGuideViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes8.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ CollageGuideViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(CollageGuideViewModel collageGuideViewModel, Continuation<? super a> continuation) {
            super(2, continuation);
            this.this$0 = collageGuideViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                CollageGuideViewModel collageGuideViewModel = this.this$0;
                Application application = collageGuideViewModel.getApplication();
                MediaPlayer mediaPlayer = new MediaPlayer();
                mediaPlayer.reset();
                mediaPlayer.setAudioStreamType(3);
                AssetFileDescriptor openRawResourceFd = application.getResources().openRawResourceFd(R$raw.collage_guide_anim);
                Intrinsics.checkNotNullExpressionValue(openRawResourceFd, "openRawResourceFd(...)");
                mediaPlayer.setDataSource(openRawResourceFd.getFileDescriptor(), openRawResourceFd.getStartOffset(), openRawResourceFd.getLength());
                mediaPlayer.prepareAsync();
                mediaPlayer.setLooping(true);
                mediaPlayer.setOnPreparedListener(new ra4(collageGuideViewModel, mediaPlayer));
                MutableStateFlow<b> mutableStateFlow = collageGuideViewModel.f13880a;
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(application, Uri.parse("android.resource://" + application.getPackageName() + "/raw/collage_guide_anim"));
                mutableStateFlow.setValue(b.a(mutableStateFlow.getValue(), 0, 0, mediaPlayer, mediaMetadataRetriever.getFrameAtTime(1, 3), 3));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: CollageGuideViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f13881a;
        public final int b;
        public final MediaPlayer c;
        public final Bitmap d;

        public b() {
            this(0);
        }

        public static b a(b bVar, int i, int i2, MediaPlayer mediaPlayer, Bitmap bitmap, int i3) {
            if ((i3 & 1) != 0) {
                i = bVar.f13881a;
            }
            if ((i3 & 2) != 0) {
                i2 = bVar.b;
            }
            if ((i3 & 4) != 0) {
                mediaPlayer = bVar.c;
            }
            if ((i3 & 8) != 0) {
                bitmap = bVar.d;
            }
            bVar.getClass();
            return new b(i, i2, mediaPlayer, bitmap);
        }

        public final boolean equals(Object obj) {
            b bVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f13881a == (bVar = (b) obj).f13881a && this.b == bVar.b && Intrinsics.areEqual(this.c, bVar.c) && Intrinsics.areEqual(this.d, bVar.d)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int a2 = l65.a(this.b, Integer.hashCode(this.f13881a) * 31, 31);
            int i2 = 0;
            MediaPlayer mediaPlayer = this.c;
            if (mediaPlayer == null) {
                i = 0;
            } else {
                i = mediaPlayer.hashCode();
            }
            int i3 = (a2 + i) * 31;
            Bitmap bitmap = this.d;
            if (bitmap != null) {
                i2 = bitmap.hashCode();
            }
            return i3 + i2;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("GuideViewState(guideTextWidth=");
            sb.append(this.f13881a);
            sb.append(", guideTextContainerGravity=");
            sb.append(this.b);
            sb.append(", mediaPlayer=");
            sb.append(this.c);
            sb.append(", videoThumb=");
            return lg2.b(sb, this.d, ')');
        }

        public /* synthetic */ b(int i) {
            this(0, GravityCompat.START, null, null);
        }

        public b(int i, int i2, MediaPlayer mediaPlayer, Bitmap bitmap) {
            this.f13881a = i;
            this.b = i2;
            this.c = mediaPlayer;
            this.d = bitmap;
        }
    }

    /* compiled from: CollageGuideViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class c {

        /* renamed from: a  reason: collision with root package name */
        public final boolean f13882a;
        public final boolean b;

        public c(boolean z, boolean z2) {
            this.f13882a = z;
            this.b = z2;
        }

        public final boolean equals(Object obj) {
            c cVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof c) && this.f13882a == (cVar = (c) obj).f13882a && this.b == cVar.b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.b) + (Boolean.hashCode(this.f13882a) * 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("PlaybackState(shouldPlay=");
            sb.append(this.f13882a);
            sb.append(", prepared=");
            return lg2.c(sb, this.b, ')');
        }
    }

    /* compiled from: CollageGuideViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<String> {
        final /* synthetic */ boolean $shouldPlay;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(boolean z) {
            super(0);
            this.$shouldPlay = z;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return " [notifyPlayState] shouldPlay=" + this.$shouldPlay;
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public CollageGuideViewModel(Application application) {
        super(application);
        Intrinsics.checkNotNullParameter(application, "app");
        Job unused = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new a(this, null), 3, null);
    }

    public static void y(MediaPlayer mediaPlayer, c cVar) {
        if (cVar.b) {
            boolean z = cVar.f13882a;
            if (z && !mediaPlayer.isPlaying()) {
                mediaPlayer.start();
            } else if (!z && mediaPlayer.isPlaying()) {
                mediaPlayer.pause();
            }
        }
    }

    public final void A(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        int i2 = 1;
        if (ogj.j(context)) {
            ResponsiveUIModel chooseMargin = new ResponsiveUIModel(context, context.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_LARGE);
            i = chooseMargin.calculateGridWidth(chooseMargin.columnCount() / 2);
        } else if (ogj.n(context)) {
            ResponsiveUIModel chooseMargin2 = new ResponsiveUIModel(context, context.getResources().getDisplayMetrics().widthPixels, 0).chooseMargin(MarginType.MARGIN_SMALL);
            i = chooseMargin2.calculateGridWidth(chooseMargin2.columnCount() / 2);
        } else {
            i = -1;
            i2 = GravityCompat.START;
        }
        MutableStateFlow<b> mutableStateFlow = this.f13880a;
        mutableStateFlow.setValue(b.a(mutableStateFlow.getValue(), i, i2, null, null, 12));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        MutableStateFlow<b> mutableStateFlow = this.f13880a;
        MediaPlayer mediaPlayer = mutableStateFlow.getValue().c;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        mutableStateFlow.setValue(b.a(mutableStateFlow.getValue(), 0, 0, null, null, 3));
    }

    public final void z(boolean z) {
        kg8.c("CollageGuideViewModel", 3, new d(z));
        c updateAndGet = this.b.updateAndGet(new UnaryOperator(z) { // from class: com.oplus.aiunit.vision.sa4

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ boolean f9819a;

            {
                this.f9819a = r1;
            }

            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                CollageGuideViewModel.c cVar = (CollageGuideViewModel.c) obj;
                Intrinsics.checkNotNull(cVar);
                boolean z2 = cVar.b;
                cVar.getClass();
                return new CollageGuideViewModel.c(this.f9819a, z2);
            }
        });
        MediaPlayer mediaPlayer = this.f13880a.getValue().c;
        if (mediaPlayer != null) {
            Intrinsics.checkNotNull(updateAndGet);
            y(mediaPlayer, updateAndGet);
        }
    }
}
