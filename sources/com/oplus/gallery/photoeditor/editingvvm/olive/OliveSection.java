package com.oplus.gallery.photoeditor.editingvvm.olive;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleOwnerKt;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.vision.a2e;
import com.oplus.aiunit.vision.a42;
import com.oplus.aiunit.vision.ala;
import com.oplus.aiunit.vision.b2e;
import com.oplus.aiunit.vision.bge;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.c1e;
import com.oplus.aiunit.vision.c21;
import com.oplus.aiunit.vision.c2e;
import com.oplus.aiunit.vision.cbh;
import com.oplus.aiunit.vision.cdj;
import com.oplus.aiunit.vision.ckd;
import com.oplus.aiunit.vision.d1e;
import com.oplus.aiunit.vision.d2e;
import com.oplus.aiunit.vision.doj;
import com.oplus.aiunit.vision.e1b;
import com.oplus.aiunit.vision.e1e;
import com.oplus.aiunit.vision.e2e;
import com.oplus.aiunit.vision.e8k;
import com.oplus.aiunit.vision.er4;
import com.oplus.aiunit.vision.f1e;
import com.oplus.aiunit.vision.f2e;
import com.oplus.aiunit.vision.g1e;
import com.oplus.aiunit.vision.g2e;
import com.oplus.aiunit.vision.gm2;
import com.oplus.aiunit.vision.gmd;
import com.oplus.aiunit.vision.gp3;
import com.oplus.aiunit.vision.h2e;
import com.oplus.aiunit.vision.han;
import com.oplus.aiunit.vision.i0d;
import com.oplus.aiunit.vision.i2e;
import com.oplus.aiunit.vision.iqd;
import com.oplus.aiunit.vision.j2e;
import com.oplus.aiunit.vision.j3e;
import com.oplus.aiunit.vision.jw1;
import com.oplus.aiunit.vision.k2e;
import com.oplus.aiunit.vision.k8i;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kpd;
import com.oplus.aiunit.vision.kw6;
import com.oplus.aiunit.vision.l22;
import com.oplus.aiunit.vision.lld;
import com.oplus.aiunit.vision.mpa;
import com.oplus.aiunit.vision.nd6;
import com.oplus.aiunit.vision.npd;
import com.oplus.aiunit.vision.o0e;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.opd;
import com.oplus.aiunit.vision.pd6;
import com.oplus.aiunit.vision.pqd;
import com.oplus.aiunit.vision.pwd;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.qwd;
import com.oplus.aiunit.vision.r1e;
import com.oplus.aiunit.vision.r2e;
import com.oplus.aiunit.vision.s1e;
import com.oplus.aiunit.vision.s2e;
import com.oplus.aiunit.vision.sch;
import com.oplus.aiunit.vision.sqd;
import com.oplus.aiunit.vision.t1e;
import com.oplus.aiunit.vision.t2e;
import com.oplus.aiunit.vision.tfj;
import com.oplus.aiunit.vision.tmc;
import com.oplus.aiunit.vision.u1e;
import com.oplus.aiunit.vision.u2e;
import com.oplus.aiunit.vision.ut7;
import com.oplus.aiunit.vision.v1e;
import com.oplus.aiunit.vision.v2e;
import com.oplus.aiunit.vision.vb;
import com.oplus.aiunit.vision.vnm;
import com.oplus.aiunit.vision.vod;
import com.oplus.aiunit.vision.vpa;
import com.oplus.aiunit.vision.w1e;
import com.oplus.aiunit.vision.w2e;
import com.oplus.aiunit.vision.w3e;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.x1e;
import com.oplus.aiunit.vision.x2e;
import com.oplus.aiunit.vision.xsk;
import com.oplus.aiunit.vision.y1e;
import com.oplus.aiunit.vision.ydb;
import com.oplus.aiunit.vision.z1e;
import com.oplus.aiunit.vision.z86;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.znk;
import com.oplus.aiunit.vision.zt4;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.addon.os.VibratorUtils;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import com.oplus.gallery.business_lib.model.config.PhotoEditorType;
import com.oplus.gallery.foundation.ui.notification.NotificationAction;
import com.oplus.gallery.foundation.ui.widget.BlockingSnackBar;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.frameextractor_lib.IMediaMetadataRetriever;
import com.oplus.gallery.photoeditor.EditingFragment;
import com.oplus.gallery.photoeditor.R$id;
import com.oplus.gallery.photoeditor.R$layout;
import com.oplus.gallery.photoeditor.R$plurals;
import com.oplus.gallery.photoeditor.R$string;
import com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection;
import com.oplus.gallery.photoeditor.editingvvm.EditingVM;
import com.oplus.gallery.photoeditor.editingvvm.olive.a;
import com.oplus.gallery.photoeditor.editingvvm.olive.f;
import com.oplus.gallery.photoeditor.editingvvm.olive.g;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveMaskView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveRecommendLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSlowMotionBar;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveStatusLayout;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailLayoutAdapter;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveThumbnailSeekBar;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveTrimView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveCoverRecommendView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.OliveStatusView;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.Event;
import com.oplus.gallery.photoeditor.editingvvm.olive.widget.rangebar.RangeBarView;
import com.oplus.gallery.photoeditor.editingvvm.preview.EditingSurfaceView;
import com.oplus.gallery.photoeditor.editingvvm.preview.b;
import com.oplus.gallery.photoeditor.editingvvm.preview.h;
import com.oplus.gallery.photoeditor.track.OLiveEditorTracker;
import com.oplus.gallery.standard_lib.util.network.NetworkMonitor;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.mediainfo.Mp4Util;
import com.support.snackbar.R$dimen;
import java.io.ByteArrayInputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.io.CloseableKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: OliveSection.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001:\u0001\bB\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection;", "Lcom/oplus/gallery/photoeditor/editingvvm/BaseEditingSection;", "Lcom/oplus/aiunit/vision/ala;", "Lcom/oplus/gallery/photoeditor/EditingFragment;", "Lcom/oplus/gallery/photoeditor/editingvvm/EditingVM;", "sectionBus", "<init>", "(Lcom/oplus/aiunit/vision/ala;)V", "OperateType", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOliveSection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OliveSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1906:1\n262#2,2:1907\n262#2,2:1909\n262#2,2:1912\n283#2,2:1914\n260#2:1916\n283#2,2:1917\n283#2,2:1919\n281#2:1921\n283#2,2:1922\n1#3:1911\n*S KotlinDebug\n*F\n+ 1 OliveSection.kt\ncom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection\n*L\n980#1:1907,2\n998#1:1909,2\n1535#1:1912,2\n1823#1:1914,2\n1824#1:1916\n1825#1:1917,2\n1834#1:1919,2\n1835#1:1921\n1836#1:1922,2\n*E\n"})
/* loaded from: classes10.dex */
public final class OliveSection extends BaseEditingSection {
    public static final doj j0 = new doj(OliveSection.class);
    public int A;
    public boolean D;
    public boolean F;
    public boolean G;
    public boolean O;
    public boolean P;
    public BlockingSnackBar Q;
    public final Lazy U;
    public boolean V;
    public gmd<Unit> Y;
    public gmd<Unit> Z;
    public gmd<Unit> a0;
    public gmd<Unit> b0;
    public Job c0;
    public final Lazy q;
    public final Lazy s;
    public final Lazy t;
    public final Lazy u;
    public OLiveStatusLayout z;
    public final Lazy r = LazyKt.lazy(new q(this));
    public final Lazy v = LazyKt.lazy(new j0(this));
    public final Lazy w = LazyKt.lazy(new s(this));
    public final Lazy x = LazyKt.lazy(new r(this));
    public final Lazy y = LazyKt.lazy(new o(this));
    public final Lazy B = LazyKt.lazy(new m0(this));
    public final Lazy C = LazyKt.lazy(new n(this));
    public boolean E = true;
    public final OLiveThumbnailLayoutAdapter H = new OLiveThumbnailLayoutAdapter(this.f);
    public final gm2 R = new gm2(this, 3);
    public final v S = new v(this);
    public final Lazy T = LazyKt.lazy(new g0(this));
    public final l0 W = new l0(this);
    public final Lazy X = LazyKt.lazy(l.INSTANCE);
    public final p d0 = new p(this);
    public final t e0 = new t(this);
    public final x f0 = new x(this);
    public final m g0 = new m(this);
    public final y h0 = new y(this);
    public final Lazy i0 = LazyKt.lazy(new k(this));

    /* compiled from: OliveSection.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/photoeditor/editingvvm/olive/OliveSection$OperateType;", "", "(Ljava/lang/String;I)V", "COVER", "EXPORT", "photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public static final class OperateType extends Enum<OperateType> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ OperateType[] $VALUES;
        public static final OperateType COVER = new OperateType("COVER", 0);
        public static final OperateType EXPORT = new OperateType("EXPORT", 1);

        private static final /* synthetic */ OperateType[] $values() {
            return new OperateType[]{COVER, EXPORT};
        }

        static {
            OperateType[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private OperateType(String str, int i) {
        }

        public static EnumEntries<OperateType> getEntries() {
            return $ENTRIES;
        }

        public static OperateType valueOf(String str) {
            return (OperateType) Enum.valueOf(OperateType.class, str);
        }

        public static OperateType[] values() {
            return (OperateType[]) $VALUES.clone();
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14850a;

        static {
            int[] iArr = new int[OLiveSlowMotionState.values().length];
            try {
                iArr[OLiveSlowMotionState.OPEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OLiveSlowMotionState.CLOSED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14850a = iArr;
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class a0 extends Lambda implements Function0<String> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $coverTimeMs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a0(long j, Bitmap bitmap) {
            super(0);
            this.$coverTimeMs = j;
            this.$bitmap = bitmap;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[showCoverBitmap] coverTimeMs: ");
            sb.append(this.$coverTimeMs);
            sb.append(", isRecycled: ");
            Bitmap bitmap = this.$bitmap;
            sb.append(bitmap != null ? Boolean.valueOf(bitmap.isRecycled()) : null);
            return sb.toString();
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            gmd<Unit> gmd;
            if (z && (gmd = this.this$0.Y) != null) {
                gmd.a(new w3e(OliveBeanId.OLIVE_SLOW_MOTION, 0, false, false, OLiveSlowMotionState.OPEN, 0, 0, -1048578));
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class b0 extends Lambda implements Function0<String> {
        final /* synthetic */ w3e $bean;
        final /* synthetic */ long $coverTimeMs;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b0(w3e w3e, long j) {
            super(0);
            this.$bean = w3e;
            this.$coverTimeMs = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("[showCoverBitmap] slidingTimeMs: ");
            w3e w3e = this.$bean;
            sb.append(w3e != null ? Long.valueOf(w3e.f) : null);
            sb.append(", coverTimeMs = ");
            return tmc.a(sb, this.$coverTimeMs, ". return");
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
            invoke(notificationAction);
            return Unit.INSTANCE;
        }

        public final void invoke(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
            if (notificationAction instanceof o0e) {
                OliveSection oliveSection = this.this$0;
                doj doj = OliveSection.j0;
                oliveSection.getClass();
                kg8.x("OliveSection", 3, h2e.INSTANCE);
                View H0 = oliveSection.H0();
                Intrinsics.checkNotNullExpressionValue(H0, "<get-tooLargeTipsLayout>(...)");
                H0.setVisibility(0);
                nd6.e(oliveSection.H0(), true, 300, null);
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection.f), null, null, new i2e(oliveSection, null), 3, null);
                return;
            }
            OliveSection oliveSection2 = this.this$0;
            doj doj2 = OliveSection.j0;
            han.e(oliveSection2.j, "NotificationVM/NotificationAction", notificationAction);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class c0 extends Lambda implements Function0<String> {
        public static final c0 INSTANCE = new c0();

        public c0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[showCoverBitmap] submitCoverToPipelineJob not finished. return";
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function0<Unit> {
        final /* synthetic */ boolean $blockOperationsFromUser;
        final /* synthetic */ OperateType $operateType;
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ boolean $isDownloading;
            final /* synthetic */ boolean $isExecuted;
            final /* synthetic */ boolean $isHdrVideo;
            final /* synthetic */ boolean $isUHdrImage;
            final /* synthetic */ boolean $needCheckProXDRComponent;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
                super(0);
                this.$needCheckProXDRComponent = z;
                this.$isUHdrImage = z2;
                this.$isExecuted = z3;
                this.$isDownloading = z4;
                this.$isHdrVideo = z5;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[checkHdrAlgorithm] needCheckProXDRComponent = " + this.$needCheckProXDRComponent + ". isUHdrImage = " + this.$isUHdrImage + ", isExecuted = " + this.$isExecuted + ", isDownloading = " + this.$isDownloading + ", isHdrVideo = " + this.$isHdrVideo;
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function1<Boolean, Unit> {
            final /* synthetic */ boolean $blockOperationsFromUser;
            final /* synthetic */ OperateType $operateType;
            final /* synthetic */ OliveSection this$0;

            /* compiled from: OliveSection.kt */
            /* loaded from: classes10.dex */
            public static final class a extends Lambda implements Function0<String> {
                final /* synthetic */ boolean $isSuccess;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public a(boolean z) {
                    super(0);
                    this.$isSuccess = z;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return c21.b(new StringBuilder("[updateCurrentCover.checkSupportability] isSuccess = "), this.$isSuccess, ". return");
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(boolean z, OliveSection oliveSection, OperateType operateType) {
                super(1);
                this.$blockOperationsFromUser = z;
                this.this$0 = oliveSection;
                this.$operateType = operateType;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z || !this.$blockOperationsFromUser) {
                    k8i<Boolean> k8i = this.this$0.c.X().c;
                    if (k8i != null) {
                        k8i.a(Boolean.TRUE);
                    }
                    OperateType operateType = this.$operateType;
                    OperateType operateType2 = OperateType.COVER;
                    OliveSection oliveSection = this.this$0;
                    if (operateType == operateType2) {
                        doj doj = OliveSection.j0;
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection.f), tfj.i(Dispatchers.INSTANCE), null, new u1e(oliveSection, null), 2, null);
                        return;
                    }
                    doj doj2 = OliveSection.j0;
                    Job unused2 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection.f), tfj.i(Dispatchers.INSTANCE), null, new t1e(oliveSection, null), 2, null);
                    return;
                }
                kg8.c("OliveSection", 3, new a(z));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(OliveSection oliveSection, boolean z, OperateType operateType) {
            super(0);
            this.this$0 = oliveSection;
            this.$blockOperationsFromUser = z;
            this.$operateType = operateType;
        }

        /* JADX WARNING: Code restructure failed: missing block: B:10:0x0028, code lost:
            if ((com.oplus.aiunit.vision.vp9.b(r0) && r0.getMetadata().getHdrType() == com.oplus.gallery.standard_lib.codec.drawable.HdrImageType.UHDR) != false) goto L_0x002c;
         */
        @Override // kotlin.jvm.functions.Function0
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void invoke() {
            /*
            // Method dump skipped, instructions count: 220
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection.d.invoke():void");
        }
    }

    /* compiled from: OliveSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$showCoverBitmap$4", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class d0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ long $coverTimeMs;
        final /* synthetic */ Bitmap $gainMap;
        final /* synthetic */ long $submitCoverTime;
        int label;
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<Unit> {
            final /* synthetic */ long $coverTimeMs;
            final /* synthetic */ long $submitCoverTime;
            final /* synthetic */ OliveSection this$0;

            /* compiled from: OliveSection.kt */
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$d0$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0933a extends Lambda implements Function0<String> {
                final /* synthetic */ long $coverTimeMs;
                final /* synthetic */ w3e $currentBean;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0933a(w3e w3e, long j) {
                    super(0);
                    this.$currentBean = w3e;
                    this.$coverTimeMs = j;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[showCoverBitmap], slidingTime:");
                    w3e w3e = this.$currentBean;
                    sb.append(w3e != null ? Long.valueOf(w3e.f) : null);
                    sb.append(", coverTime:");
                    sb.append(this.$coverTimeMs);
                    return sb.toString();
                }
            }

            /* compiled from: OliveSection.kt */
            /* loaded from: classes10.dex */
            public static final class b extends Lambda implements Function0<String> {
                final /* synthetic */ long $submitCoverTime;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(long j) {
                    super(0);
                    this.$submitCoverTime = j;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    StringBuilder sb = new StringBuilder("[showCoverBitmap] submitCoverCost: ");
                    long j = this.$submitCoverTime;
                    kg8 kg8 = kg8.f6299a;
                    return wr3.a(j, sb);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(OliveSection oliveSection, long j, long j2) {
                super(0);
                this.this$0 = oliveSection;
                this.$coverTimeMs = j;
                this.$submitCoverTime = j2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final void invoke() {
                OliveSection oliveSection = this.this$0;
                doj doj = OliveSection.j0;
                w3e w3e = (w3e) han.b(oliveSection.j, "OliveVM/UiState");
                kg8.i("OliveSection", new C0933a(w3e, this.$coverTimeMs), 2);
                if (w3e == null || w3e.f == this.$coverTimeMs) {
                    this.this$0.y0(this.$coverTimeMs);
                }
                this.this$0.c0 = null;
                kg8.c("OliveSection", 3, new b(this.$submitCoverTime));
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d0(Bitmap bitmap, Bitmap bitmap2, OliveSection oliveSection, long j, long j2, Continuation<? super d0> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$gainMap = bitmap2;
            this.this$0 = oliveSection;
            this.$coverTimeMs = j;
            this.$submitCoverTime = j2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d0(this.$bitmap, this.$gainMap, this.this$0, this.$coverTimeMs, this.$submitCoverTime, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                pwd pwd = new pwd(this.$bitmap, this.$gainMap);
                OliveSection oliveSection = this.this$0;
                gmd<Unit> gmd = oliveSection.b0;
                if (gmd != null) {
                    gmd.a(pwd, new a(oliveSection, this.$coverTimeMs, this.$submitCoverTime));
                }
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((d0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function0<EditingSurfaceView> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final EditingSurfaceView invoke() {
            return (EditingSurfaceView) this.$sectionBus.e().findViewById(R$id.picture_gl_root_view);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class e0 extends Lambda implements Function0<g> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e0(OliveSection oliveSection, ala<EditingFragment, EditingVM> ala) {
            super(0);
            this.this$0 = oliveSection;
            this.$sectionBus = ala;
        }

        @Override // kotlin.jvm.functions.Function0
        public final g invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            BaseActivity baseActivity = oliveSection.f;
            vpa vpa = oliveSection.j;
            View e = this.$sectionBus.e();
            View I0 = this.this$0.I0();
            Intrinsics.checkNotNullExpressionValue(I0, "access$getToolbarLayout(...)");
            return new g(baseActivity, vpa, e, I0, this.this$0.G0());
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class f0 extends Lambda implements Function0<OLiveSlowMotionBar> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class a {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14851a;

            static {
                int[] iArr = new int[RangeBarView.SelectAreaEvent.values().length];
                try {
                    iArr[RangeBarView.SelectAreaEvent.START.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RangeBarView.SelectAreaEvent.UPDATED.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RangeBarView.SelectAreaEvent.END.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f14851a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f0(ala<EditingFragment, EditingVM> ala, OliveSection oliveSection) {
            super(0);
            this.$sectionBus = ala;
            this.this$0 = oliveSection;
        }

        /* access modifiers changed from: private */
        public static final void invoke$lambda$1$lambda$0(Ref.LongRef longRef, OliveSection oliveSection, RangeBarView.SelectAreaEvent selectAreaEvent, boolean z, float f, float f2) {
            float f3;
            String str;
            Intrinsics.checkNotNullParameter(longRef, "$startSlidingTimeMs");
            Intrinsics.checkNotNullParameter(oliveSection, "this$0");
            Intrinsics.checkNotNullParameter(selectAreaEvent, NotificationCompat.CATEGORY_EVENT);
            if (z) {
                f3 = f;
            } else {
                f3 = f2;
            }
            int i = a.f14851a[selectAreaEvent.ordinal()];
            if (i == 1) {
                doj doj = OliveSection.j0;
                longRef.element = oliveSection.A0().f;
                han.e(oliveSection.j, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f3), Boolean.FALSE);
                oliveSection.E = false;
            } else if (i == 2) {
                doj doj2 = OliveSection.j0;
                han.e(oliveSection.j, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f3), Boolean.FALSE);
            } else if (i == 3) {
                gmd<Unit> gmd = oliveSection.Y;
                if (gmd != null) {
                    str = "OliveVM/UpdateSlidingTimeMsWithPercent";
                    gmd.a(new w3e(OliveBeanId.OLIVE_SLOW_MOTION_POSITION, 0, false, false, null, MathKt.roundToLong(((float) oliveSection.A0().y) * f), MathKt.roundToLong(((float) oliveSection.A0().y) * f2), -100663298));
                } else {
                    str = "OliveVM/UpdateSlidingTimeMsWithPercent";
                }
                if (oliveSection.A0().g > 0) {
                    han.e(oliveSection.j, str, Float.valueOf(((float) longRef.element) / ((float) oliveSection.A0().g)), Boolean.FALSE);
                }
                if (longRef.element == oliveSection.A0().b) {
                    oliveSection.y0(oliveSection.A0().b);
                }
                oliveSection.E = true;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveSlowMotionBar invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            View inflate = oliveSection.n0().inflate(R$layout.picture3d_editor_olive_slow_motion_bar, (ViewGroup) ((RelativeLayout) this.$sectionBus.e().findViewById(R$id.photo_editor_ui_framework)), false);
            Intrinsics.checkNotNull(inflate, "null cannot be cast to non-null type com.oplus.gallery.photoeditor.editingvvm.olive.widget.OLiveSlowMotionBar");
            OLiveSlowMotionBar oLiveSlowMotionBar = (OLiveSlowMotionBar) inflate;
            oLiveSlowMotionBar.setSlowMotionPositionListener(new k2e(new Ref.LongRef(), this.this$0));
            return oLiveSlowMotionBar;
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<Long, Bitmap, Unit> {
        public g(Object obj) {
            super(2, obj, OliveSection.class, "onSeekCapturedFrame", "onSeekCapturedFrame(JLandroid/graphics/Bitmap;)V", 0);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Long l, Bitmap bitmap) {
            invoke(l.longValue(), bitmap);
            return Unit.INSTANCE;
        }

        public final void invoke(long j, Bitmap bitmap) {
            OliveSection oliveSection = (OliveSection) this.receiver;
            doj doj = OliveSection.j0;
            if (!oliveSection.D0().b.e) {
                jw1 jw1 = oliveSection.G0().f14904a.g;
                lld lld = jw1 instanceof lld ? (lld) jw1 : null;
                boolean z = false;
                if (lld != null) {
                    if (lld.o || lld.p) {
                        z = true;
                    }
                }
                if (!z) {
                    if (oliveSection.A0().g > 0 && oliveSection.D0().getHasInitPos()) {
                        float f = ((float) (j / oliveSection.A0().g)) / 1000.0f;
                        if (((double) Math.abs(f - oliveSection.D0().getSelectPosition())) > 0.02d && !oliveSection.D0().b.y) {
                            kg8.b("OliveSection", 3, "[onSeekCapturedFrame] incorrect frame, " + f + ", " + oliveSection.D0().getSelectPosition());
                            return;
                        }
                    }
                    if (bitmap == null) {
                        kg8.s("OliveSection", 3, null, a2e.INSTANCE, 4);
                        return;
                    }
                    Bitmap q = a42.q(bitmap, ((float) xsk.d(oliveSection.D0().getTrimViewSize())) / ((float) xsk.d(a42.r(bitmap))));
                    if (q == null) {
                        kg8.c("OliveSection", 3, z1e.INSTANCE);
                    } else {
                        bitmap = q;
                    }
                    Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection), tfj.i(Dispatchers.INSTANCE), null, new y1e(oliveSection, bitmap, null), 2, null);
                }
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class g0 extends Lambda implements Function0<j3e> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g0(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final j3e invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return new j3e(oliveSection.j);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class h implements sch {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveSection f14852a;

        public h(OliveSection oliveSection) {
            this.f14852a = oliveSection;
        }

        @Override // com.oplus.aiunit.vision.sch
        public final void a() {
            OliveSection oliveSection = this.f14852a;
            if (oliveSection.V) {
                oliveSection.V = false;
                return;
            }
            han.e(oliveSection.j, "StickerVM/CheckPlayVideoFpsAndProxy", Boolean.FALSE);
            kg8.b("OliveSection", 3, "[onPlayStop]");
            oliveSection.D0().b.setDrawPlayPos(false);
            OLiveStatusLayout oLiveStatusLayout = oliveSection.z;
            if (oLiveStatusLayout != null) {
                oLiveStatusLayout.setOliveSetCoverViewEnable(true);
            }
            OLiveStatusLayout oLiveStatusLayout2 = oliveSection.z;
            if (oLiveStatusLayout2 != null) {
                oLiveStatusLayout2.setOliveExportPhotoViewEnable(true);
            }
        }

        @Override // com.oplus.aiunit.vision.sch
        public final void b(long j, long j2, long j3) {
            float f;
            long j4;
            boolean z;
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.f14852a;
            long j5 = 0;
            if (oliveSection.A0().u == OLiveSlowMotionState.OPEN) {
                f = ((float) oliveSection.A0().z) / ((float) oliveSection.A0().y);
                float f2 = ((float) oliveSection.A0().A) / ((float) oliveSection.A0().y);
                float f3 = f2 - f;
                float f4 = 1.0f - f2;
                float f5 = (float) j2;
                long j6 = (long) (f5 * f);
                long j7 = (long) (f5 * f4);
                long j8 = (j3 - j6) - j7;
                if (j < j6) {
                    f = (f * ((float) j)) / ((float) j6);
                } else {
                    if (j6 > j || j > j6 + j8) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        f = f + f3 + ((f4 * ((float) ((j - j8) - j6))) / ((float) j7));
                    } else if (j8 != 0) {
                        f += (f3 * ((float) (j - j6))) / ((float) j8);
                    }
                }
            } else {
                f = ((float) j) / ((float) j2);
            }
            if (oliveSection.A0().j != -1) {
                j5 = oliveSection.A0().j;
            }
            if (oliveSection.A0().k == -1) {
                j4 = oliveSection.A0().g;
            } else {
                j4 = oliveSection.A0().k;
            }
            oliveSection.D0().setPlayPosPercent(RangesKt.coerceIn(f, ((float) j5) / ((float) oliveSection.A0().g), ((float) j4) / ((float) oliveSection.A0().g)));
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class h0 extends Lambda implements Function0<String> {
        public static final h0 INSTANCE = new h0();

        public h0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[startSelectMoveAnimator] is already in cover, no need animator";
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class i extends Lambda implements Function0<Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            oliveSection.N0();
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class i0 extends Lambda implements Function0<View> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i0(ala<EditingFragment, EditingVM> ala, OliveSection oliveSection) {
            super(0);
            this.$sectionBus = ala;
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            View inflate = oliveSection.n0().inflate(R$layout.picture3d_editor_olive_too_large_tip, (ViewGroup) ((RelativeLayout) this.$sectionBus.e().findViewById(R$id.photo_editor_ui_framework)), false);
            ((TextView) inflate.findViewById(R$id.olive_edit_olive_tip_tx)).setText(this.this$0.f.getResources().getQuantityString(R$plurals.photoeditorpage_olive_video_too_large_tip_plural, 1, 1));
            return inflate;
        }
    }

    /* compiled from: OliveSection.kt */
    @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$initRes$5", f = "OliveSection.kt", i = {}, l = {902}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class j extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$initRes$5$1", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* loaded from: classes10.dex */
        public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;
            final /* synthetic */ OliveSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(OliveSection oliveSection, Continuation<? super a> continuation) {
                super(2, continuation);
                this.this$0 = oliveSection;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                npd npd;
                Pair pair;
                Object obj2;
                f.a aVar;
                Throwable th;
                LongRange longRange;
                Throwable th2;
                long j;
                long j2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    OliveSection oliveSection = this.this$0;
                    doj doj = OliveSection.j0;
                    f B0 = oliveSection.B0();
                    opd opd = (opd) han.b(B0.f14883a, "InputArgumentsVM/OLivePhotoDataSource");
                    if (opd != null) {
                        Uri uri = opd.f8155a;
                        if (uri == null) {
                            uri = opd.d;
                        }
                        npd npd2 = opd.c;
                        if (npd2 == null) {
                            npd = opd.f;
                        } else {
                            npd = npd2;
                        }
                        i0d i0d = npd.h;
                        if (npd2 == null) {
                            npd2 = opd.f;
                        }
                        long j3 = npd2.i;
                        if (!(i0d == null || (pair = TuplesKt.to(Long.valueOf(i0d.b), Long.valueOf(i0d.c))) == null)) {
                            long longValue = ((Number) pair.component1()).longValue();
                            long longValue2 = ((Number) pair.component2()).longValue();
                            try {
                                Result.Companion companion = Result.Companion;
                                ut7 j4 = ut7.j();
                                Context context = zt4.f13129a;
                                if (context == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context = null;
                                }
                                ParcelFileDescriptor e = j4.e(context, uri);
                                if (e != null) {
                                    Intrinsics.checkNotNull(e);
                                    IMediaMetadataRetriever create = IMediaMetadataRetriever.Companion.create(IMediaMetadataRetriever.MediaMetadataRetrieverVendor.TBL);
                                    try {
                                        FileDescriptor fileDescriptor = e.getFileDescriptor();
                                        Intrinsics.checkNotNullExpressionValue(fileDescriptor, "getFileDescriptor(...)");
                                        try {
                                            create.setDataSource(fileDescriptor, longValue, longValue2);
                                            String extractMetadata = create.extractMetadata(9);
                                            if (extractMetadata != null) {
                                                j = Long.parseLong(extractMetadata);
                                            } else {
                                                j = 0;
                                            }
                                            B0.f = j;
                                            String extractMetadata2 = create.extractMetadata(32);
                                            if (extractMetadata2 != null) {
                                                j2 = Long.parseLong(extractMetadata2);
                                            } else {
                                                j2 = 0;
                                            }
                                            if (!(B0.f == 0 || j2 == 0)) {
                                                B0.e = (int) (((float) B0.f) / ((float) j2));
                                                kg8.c("OlivePreviewController", 3, new c1e(B0, j2));
                                                Unit unit = Unit.INSTANCE;
                                                AutoCloseableKt.closeFinally(create, null);
                                                CloseableKt.closeFinally(e, null);
                                            }
                                            kg8.l("OlivePreviewController", 5, "extractMetadata error " + B0.f + ' ' + j2 + ", no need do more", null);
                                            AutoCloseableKt.closeFinally(create, null);
                                            CloseableKt.closeFinally(e, null);
                                        } catch (Throwable th3) {
                                            th2 = th3;
                                            throw th2;
                                        }
                                    } catch (Throwable th4) {
                                        th2 = th4;
                                    }
                                }
                                ut7 j5 = ut7.j();
                                Context context2 = zt4.f13129a;
                                if (context2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("context");
                                    context2 = null;
                                }
                                ParcelFileDescriptor e2 = j5.e(context2, uri);
                                if (e2 != null) {
                                    Intrinsics.checkNotNull(e2);
                                    FileInputStream fileInputStream = new FileInputStream(e2.getFileDescriptor());
                                    ByteArrayInputStream a2 = i0d.a(fileInputStream);
                                    CloseableKt.closeFinally(fileInputStream, null);
                                    String livePhotoExtension = Mp4Util.getLivePhotoExtension(a2);
                                    CloseableKt.closeFinally(a2, null);
                                    if (livePhotoExtension == null) {
                                        livePhotoExtension = "";
                                    }
                                    kg8.s("OlivePreviewController", 3, null, new d1e(livePhotoExtension), 4);
                                    f.a aVar2 = (f.a) ydb.b(livePhotoExtension, new OlivePreviewController$initSourceMetaData$2$2$2());
                                    if (aVar2 != null) {
                                        Intrinsics.checkNotNull(aVar2);
                                        B0.d.clear();
                                        List<Long> a3 = aVar2.a();
                                        if (a3 != null) {
                                            ArrayList arrayList = B0.d;
                                            for (Number number : a3) {
                                                long longValue3 = number.longValue();
                                                TimeUnit timeUnit = TimeUnit.MICROSECONDS;
                                                long millis = timeUnit.toMillis(longValue3);
                                                if (Math.abs(millis - timeUnit.toMillis(j3)) <= ((long) B0.e)) {
                                                    kg8.s("OlivePreviewController", 3, null, new e1e(j3), 4);
                                                    longRange = null;
                                                } else {
                                                    long j6 = (long) B0.e;
                                                    longRange = new LongRange(millis - j6, millis + j6);
                                                }
                                                if (longRange != null) {
                                                    arrayList.add(longRange);
                                                }
                                            }
                                        }
                                        CollectionsKt.reverse(B0.d);
                                        kg8.b("OlivePreviewController", 3, "initSourceMetaData: invalidSeekRangeList=" + B0.d + ", frameDuration=" + B0.e);
                                        th = null;
                                    } else {
                                        th = null;
                                        aVar2 = null;
                                    }
                                    CloseableKt.closeFinally(e2, th);
                                    aVar = aVar2;
                                } else {
                                    aVar = null;
                                }
                                obj2 = Result.m99constructorimpl(aVar);
                            } catch (Throwable th5) {
                                Result.Companion companion2 = Result.Companion;
                                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th5));
                            }
                            Throwable r0 = Result.m102exceptionOrNullimpl(obj2);
                            if (r0 != null) {
                                kg8.m("OlivePreviewController", 3, r0, f1e.INSTANCE);
                            }
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j(OliveSection oliveSection, Continuation<? super j> continuation) {
            super(2, continuation);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineDispatcher io2 = Dispatchers.getIO();
                a aVar = new a(this.this$0, null);
                this.label = 1;
                if (BuildersKt.withContext(io2, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            OliveSection oliveSection = this.this$0;
            gmd<Unit> gmd = oliveSection.Y;
            if (gmd != null) {
                gmd.a(new w3e(OliveBeanId.TOTAL_DURATION, oliveSection.B0().f, false, false, null, 0, 0, -66));
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((j) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class j0 extends Lambda implements Function0<RelativeLayout> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public j0(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final RelativeLayout invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return (RelativeLayout) oliveSection.I0().findViewById(R$id.olive_edit_toolbar);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class k extends Lambda implements Function0<Boolean> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return Boolean.valueOf(Intrinsics.areEqual(han.b(oliveSection.j, "InputArgumentsVM/EditType"), PhotoEditorType.OLIVE_SLOW_MOTION.getTag()));
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class k0 extends Lambda implements Function0<View> {
        final /* synthetic */ ala<EditingFragment, EditingVM> $sectionBus;
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public k0(ala<EditingFragment, EditingVM> ala, OliveSection oliveSection) {
            super(0);
            this.$sectionBus = ala;
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return oliveSection.n0().inflate(R$layout.picture3d_editor_olive_toolbar, (ViewGroup) ((RelativeLayout) this.$sectionBus.e().findViewById(R$id.photo_editor_ui_framework)), false);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class l extends Lambda implements Function0<Boolean> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_live_photo_slow_motion", false, 6));
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class l0 implements sqd {

        /* renamed from: a  reason: collision with root package name */
        public long f14853a;
        public final /* synthetic */ OliveSection b;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ float $selectPosPercent;
            final /* synthetic */ OliveSection this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(float f, OliveSection oliveSection) {
                super(0);
                this.$selectPosPercent = f;
                this.this$0 = oliveSection;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSelectSeekComplete] selectPosPercent:" + this.$selectPosPercent + ", isSelectAutoSeeking:" + this.this$0.F;
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            public static final b INSTANCE = new b();

            public b() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSelectSeekComplete] selectPosPercent is NaN. return";
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ w3e $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(w3e w3e) {
                super(0);
                this.$it = w3e;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSelectSeekComplete] bean: slidingTimeMs: " + this.$it.f + ", coverTimeMs: " + this.$it.b;
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onSelectSeekStart]";
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class e extends Lambda implements Function0<String> {
            public static final e INSTANCE = new e();

            public e() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onTrimSeekStart]: hide olive recommend layout";
            }
        }

        public l0(OliveSection oliveSection) {
            this.b = oliveSection;
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void j(float f) {
            doj doj = OliveSection.j0;
            han.e(this.b.j, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f), Boolean.FALSE);
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void l() {
            cbh Q;
            kg8.c("OliveSection", 3, d.INSTANCE);
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.b;
            mpa mpa = oliveSection.B0().b;
            if (!(mpa == null || (Q = mpa.Q()) == null)) {
                Q.X();
            }
            oliveSection.P = false;
            oliveSection.G = true;
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void o(float f) {
            boolean z;
            OliveSection oliveSection = this.b;
            kg8.c("OliveSection", 3, new a(f, oliveSection));
            oliveSection.G = false;
            if (Float.isNaN(f)) {
                kg8.s("OliveSection", 3, null, b.INSTANCE, 4);
                return;
            }
            vpa vpa = oliveSection.j;
            han.e(vpa, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f), Boolean.FALSE);
            if (!oliveSection.F) {
                er4 er4 = ((kpd) oliveSection.B.getValue()).f;
                boolean z2 = true;
                if (er4 == null || !er4.f()) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    oliveSection.S0(false, false);
                    w3e w3e = (w3e) han.b(vpa, "OliveVM/UiState");
                    if (w3e != null) {
                        kg8.c("OliveSection", 3, new c(w3e));
                        int i = (w3e.f > w3e.b ? 1 : (w3e.f == w3e.b ? 0 : -1));
                        if (i == 0) {
                            z2 = false;
                        }
                        oliveSection.P = z2;
                        if (i == 0) {
                            oliveSection.C0().f14901a.setVisibility(0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            oliveSection.F = false;
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void p(float f, float f2, float f3, boolean z) {
            boolean z2;
            boolean z3;
            boolean z4;
            boolean z5;
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.b;
            float f4 = ((float) oliveSection.A0().g) * f3;
            boolean z6 = true;
            if (!z || f4 <= ((float) oliveSection.A0().b)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z || f4 >= ((float) oliveSection.A0().b)) {
                z3 = false;
            } else {
                z3 = true;
            }
            vpa vpa = oliveSection.j;
            if (z2 || z3) {
                han.e(vpa, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f3), Boolean.FALSE);
            }
            long j = this.f14853a;
            if (Float.isNaN(f) || Float.isNaN(f2)) {
                kg8.s("OliveSection", 3, null, w2e.INSTANCE, 4);
                return;
            }
            float f5 = ((float) oliveSection.A0().b) / ((float) oliveSection.A0().g);
            float f6 = ((float) j) / ((float) oliveSection.A0().g);
            if (f > f5 || f5 > f2) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!z4) {
                OLiveRecommendLayout C0 = oliveSection.C0();
                OliveCoverRecommendView oliveCoverRecommendView = C0.f14901a;
                if (oliveCoverRecommendView.getVisibility() == 0) {
                    oliveCoverRecommendView.setVisibility(4);
                    C0.e = false;
                } else {
                    C0.e = true;
                }
                han.e(vpa, "PreviewVM/IsTouchable", Boolean.FALSE);
                oliveSection.z0(OperateType.COVER, false);
            } else {
                if (f > f6 || f6 > f2) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (z5) {
                    if (j == oliveSection.A0().b) {
                        oliveSection.y0(oliveSection.A0().b);
                    }
                    han.e(vpa, "OliveVM/UpdateSlidingTimeMsWithPercent", Float.valueOf(f6), Boolean.FALSE);
                }
            }
            if (z) {
                han.e(vpa, "OliveVM/UpdateLeftHandleTimeMsWithPercent", Float.valueOf(f));
            } else {
                han.e(vpa, "OliveVM/UpdateRightHandleTimeMsWithPercent", Float.valueOf(f2));
            }
            oliveSection.D0().b.l(oliveSection.A0().f);
            oliveSection.D0().invalidate();
            oliveSection.C0().setVisibility(0);
            View view = oliveSection.d;
            if (view != null) {
                view.setVisibility(0);
            }
            if (oliveSection.G0().getVisibility() != 4) {
                z6 = false;
            }
            if (z6) {
                oliveSection.G0().setVisibility(0);
            }
            oliveSection.D0().setPlayViewInvisible(false);
            kg8.c("OliveSection", 3, x2e.INSTANCE);
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void s(float f, float f2, boolean z) {
            boolean z2;
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.b;
            View view = oliveSection.d;
            if (view != null) {
                view.setVisibility(4);
            }
            if (oliveSection.G0().getVisibility() == 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                oliveSection.G0().setVisibility(4);
            }
            oliveSection.D0().setPlayViewInvisible(true);
            vpa vpa = oliveSection.j;
            Object[] objArr = new Object[2];
            if (!z) {
                f = f2;
            }
            objArr[0] = Float.valueOf(f);
            objArr[1] = Boolean.FALSE;
            han.e(vpa, "OliveVM/UpdateSlidingTimeMsWithPercent", objArr);
        }

        @Override // com.oplus.aiunit.vision.sqd
        public final void t() {
            cbh Q;
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.b;
            this.f14853a = oliveSection.A0().f;
            mpa mpa = oliveSection.B0().b;
            if (!(mpa == null || (Q = mpa.Q()) == null)) {
                Q.X();
            }
            oliveSection.P = false;
            oliveSection.C0().setVisibility(4);
            kg8.c("OliveSection", 3, e.INSTANCE);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class m extends Lambda implements Function1<NotificationAction, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
            invoke(notificationAction);
            return Unit.INSTANCE;
        }

        public final void invoke(NotificationAction notificationAction) {
            Intrinsics.checkNotNullParameter(notificationAction, "it");
            if (notificationAction instanceof NotificationAction.f) {
                this.this$0.O = ((NotificationAction.f) notificationAction).g;
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class m0 extends Lambda implements Function0<kpd> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m0(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final kpd invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return new kpd(oliveSection.f);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class n extends Lambda implements Function0<qwd> {
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function1<NotificationAction, Unit> {
            final /* synthetic */ OliveSection this$0;

            /* compiled from: OliveSection.kt */
            /* renamed from: com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$n$a$a  reason: collision with other inner class name */
            /* loaded from: classes10.dex */
            public static final class C0934a extends Lambda implements Function0<String> {
                final /* synthetic */ NotificationAction $action;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public C0934a(NotificationAction notificationAction) {
                    super(0);
                    this.$action = notificationAction;
                }

                @Override // kotlin.jvm.functions.Function0
                public final String invoke() {
                    return "[checkSupportability] action = " + this.$action;
                }
            }

            /* compiled from: OliveSection.kt */
            @DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$oliveCoverProXDRComponentCheckStrategy$2$1$2", f = "OliveSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
            /* loaded from: classes10.dex */
            public static final class b extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ NotificationAction $action;
                int label;
                final /* synthetic */ OliveSection this$0;

                /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
                public b(OliveSection oliveSection, NotificationAction notificationAction, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.this$0 = oliveSection;
                    this.$action = notificationAction;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.this$0, this.$action, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label == 0) {
                        ResultKt.throwOnFailure(obj);
                        OliveSection oliveSection = this.this$0;
                        doj doj = OliveSection.j0;
                        han.e(oliveSection.j, "NotificationVM/NotificationAction", this.$action);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }

                public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                    return ((b) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(OliveSection oliveSection) {
                super(1);
                this.this$0 = oliveSection;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(NotificationAction notificationAction) {
                invoke(notificationAction);
                return Unit.INSTANCE;
            }

            public final void invoke(NotificationAction notificationAction) {
                Intrinsics.checkNotNullParameter(notificationAction, TrackHelper.KEY_ACTION_NAME);
                kg8.c("OliveVM", 3, new C0934a(notificationAction));
                OliveSection oliveSection = this.this$0;
                doj doj = OliveSection.j0;
                Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection.f), tfj.i(Dispatchers.INSTANCE), null, new b(this.this$0, notificationAction, null), 2, null);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final qwd invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            Context applicationContext = oliveSection.f.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            return new qwd(applicationContext, new a(this.this$0));
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class o extends Lambda implements Function0<OLiveMaskView> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public o(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveMaskView invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return (OLiveMaskView) oliveSection.I0().findViewById(R$id.olive_edit_thumbnail_mask);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class p extends Lambda implements Function1<w3e, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ w3e $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(w3e w3e) {
                super(0);
                this.$it = w3e;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[oliveObserver] id=" + this.$it.f11542a;
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ w3e $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(w3e w3e) {
                super(0);
                this.$it = w3e;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[oliveObserver] do nothing. id: " + this.$it.f11542a;
            }
        }

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public /* synthetic */ class c {

            /* renamed from: a  reason: collision with root package name */
            public static final /* synthetic */ int[] f14854a;

            static {
                int[] iArr = new int[OliveBeanId.values().length];
                try {
                    iArr[OliveBeanId.RECOVER.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[OliveBeanId.COVER.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[OliveBeanId.SLIDING.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[OliveBeanId.THUMBNAIL_LIST.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[OliveBeanId.ADSORBENT_LIST.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[OliveBeanId.TOTAL_DURATION.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_EXPORT_IMAGE.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[OliveBeanId.OLIVE_SLOW_MOTION.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[OliveBeanId.FIRST_THUMBNAIL_LOADED.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[OliveBeanId.LAST_THUMBNAIL_LOADED.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                f14854a = iArr;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(w3e w3e) {
            invoke(w3e);
            return Unit.INSTANCE;
        }

        public final void invoke(w3e w3e) {
            vod vod;
            int i;
            String str;
            COUISnackBar cOUISnackBar;
            Intrinsics.checkNotNullParameter(w3e, "it");
            kg8.c("OliveSection", 3, new a(w3e));
            boolean z = true;
            Long l = null;
            boolean z2 = false;
            switch (c.f14854a[w3e.f11542a.ordinal()]) {
                case 1:
                    OliveSection oliveSection = this.this$0;
                    doj doj = OliveSection.j0;
                    oliveSection.getClass();
                    kg8.x("OliveSection", 3, new v1e(w3e));
                    oliveSection.D0().setAdsorbentLengthList(w3e.i);
                    vpa vpa = oliveSection.j;
                    w3e w3e2 = (w3e) han.b(vpa, "OliveVM/UiState");
                    if (w3e2 == null) {
                        kg8.H("OliveSection", 3, w1e.INSTANCE);
                    } else {
                        oliveSection.y0(w3e2.b);
                        Integer num = (Integer) han.b(vpa, "PageManagementVM/StrategyID");
                        int i2 = R$id.strategy_specific_olive_slow_motion;
                        if (num != null && num.intValue() == i2) {
                            oliveSection.J0();
                        }
                        if (oliveSection.F0()) {
                            ViewGroup.LayoutParams layoutParams = oliveSection.G0().getLayoutParams();
                            RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
                            if (layoutParams2 != null) {
                                layoutParams2.addRule(2, R$id.title_bar_container);
                                layoutParams2.addRule(14);
                                OLiveSlowMotionState oLiveSlowMotionState = oliveSection.A0().u;
                                OLiveSlowMotionState oLiveSlowMotionState2 = OLiveSlowMotionState.CLOSED;
                                BaseActivity baseActivity = oliveSection.f;
                                if (oLiveSlowMotionState == oLiveSlowMotionState2) {
                                    a E0 = oliveSection.E0();
                                    Resources resources = baseActivity.getResources();
                                    Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                                    layoutParams2.bottomMargin = E0.l(resources);
                                } else {
                                    a E02 = oliveSection.E0();
                                    Resources resources2 = baseActivity.getResources();
                                    Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                                    layoutParams2.bottomMargin = E02.c(resources2);
                                }
                            }
                            oliveSection.f0(oliveSection.G0(), null);
                            if (oliveSection.A0().u == OLiveSlowMotionState.CLOSED) {
                                oliveSection.G0().setVisibility(8);
                            } else {
                                nd6.e(oliveSection.G0(), true, 300, null);
                            }
                        }
                    }
                    this.this$0.M0(w3e, false);
                    return;
                case 2:
                    OliveSection oliveSection2 = this.this$0;
                    long j = w3e.b;
                    Bitmap bitmap = w3e.c;
                    Bitmap bitmap2 = w3e.d;
                    doj doj2 = OliveSection.j0;
                    oliveSection2.Q0(j, bitmap, bitmap2);
                    return;
                case 3:
                    OliveSection oliveSection3 = this.this$0;
                    doj doj3 = OliveSection.j0;
                    vpa vpa2 = oliveSection3.j;
                    long j2 = w3e.f;
                    long j3 = w3e.b;
                    if (j2 != j3 || w3e.p) {
                        z86 z86 = (z86) han.b(vpa2, "OperatingVM/ImagePack");
                        if (z86 == null || (vod = z86.d) == null || w3e.f != vod.b) {
                            z = false;
                        }
                        if (z) {
                            z86 z862 = (z86) han.b(vpa2, "OperatingVM/ImagePack");
                            vod vod2 = z862 != null ? z862.d : null;
                            if (vod2 == null) {
                                kg8.l("OliveSection", 3, "[showOriginalCoverWithoutHdr] failed for originalCoverItem is null.", null);
                            } else {
                                z2 = oliveSection3.Q0(vod2.b, vod2.f11359a, vod2.c);
                            }
                        }
                    } else {
                        z2 = oliveSection3.Q0(j3, w3e.c, w3e.d);
                    }
                    if (!z2) {
                        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(oliveSection3.f), tfj.i(Dispatchers.INSTANCE), null, new e2e(w3e.f, oliveSection3, null), 2, null);
                        return;
                    }
                    return;
                case 4:
                    OliveSection oliveSection4 = this.this$0;
                    List<pqd> list = w3e.h;
                    doj doj4 = OliveSection.j0;
                    oliveSection4.getClass();
                    kg8.c("OliveSection", 3, new c2e(list));
                    OLiveThumbnailLayoutAdapter oLiveThumbnailLayoutAdapter = oliveSection4.H;
                    oLiveThumbnailLayoutAdapter.getClass();
                    Intrinsics.checkNotNullParameter(list, "oLiveThumbnailData");
                    oLiveThumbnailLayoutAdapter.b = list;
                    oLiveThumbnailLayoutAdapter.notifyDataSetChanged();
                    w3e w3e3 = (w3e) han.b(oliveSection4.j, "OliveVM/UiState");
                    if (w3e3 != null) {
                        Long valueOf = Long.valueOf(w3e3.g);
                        if (!(valueOf.longValue() > 0)) {
                            valueOf = null;
                        }
                        if (valueOf != null) {
                            long longValue = valueOf.longValue();
                            OLiveThumbnailSeekBar D0 = oliveSection4.D0();
                            Long valueOf2 = Long.valueOf(w3e3.f);
                            if (!(valueOf2.longValue() >= 0)) {
                                valueOf2 = null;
                            }
                            long longValue2 = valueOf2 != null ? valueOf2.longValue() : 0;
                            Long valueOf3 = Long.valueOf(w3e3.j);
                            if (!(valueOf3.longValue() >= 0)) {
                                valueOf3 = null;
                            }
                            long longValue3 = valueOf3 != null ? valueOf3.longValue() : 0;
                            Long valueOf4 = Long.valueOf(w3e3.k);
                            if (valueOf4.longValue() >= 0) {
                                z2 = true;
                            }
                            if (z2) {
                                l = valueOf4;
                            }
                            D0.d(longValue, longValue2, longValue3, l != null ? l.longValue() : longValue);
                        }
                    }
                    oliveSection4.S0(true, true);
                    return;
                case 5:
                    OliveSection oliveSection5 = this.this$0;
                    List<Long> list2 = w3e.i;
                    doj doj5 = OliveSection.j0;
                    oliveSection5.D0().setAdsorbentLengthList(list2);
                    return;
                case 6:
                    OliveSection oliveSection6 = this.this$0;
                    doj doj6 = OliveSection.j0;
                    oliveSection6.getClass();
                    kg8.c("OliveSection", 3, r1e.INSTANCE);
                    OLiveThumbnailSeekBar D02 = oliveSection6.D0();
                    s1e s1e = new s1e(oliveSection6, false);
                    D02.getClass();
                    Intrinsics.checkNotNullParameter(s1e, Constants.METHOD_CALLBACK);
                    D02.post(new gp3(1, D02, s1e));
                    return;
                case 7:
                    OliveSection oliveSection7 = this.this$0;
                    if (oliveSection7.Q == null) {
                        Resources resources3 = oliveSection7.g;
                        if (resources3 != null) {
                            i = resources3.getDimensionPixelSize(R$dimen.coui_snack_bar_margin_bottom);
                        } else {
                            i = ogj.a(com.oplus.gallery.photoeditor.R$dimen.photo_editor_margin_88_dp);
                        }
                        if (resources3 == null || (str = resources3.getString(R$string.picture3d_editor_olive_export_success)) == null) {
                            str = "";
                        }
                        int i3 = BlockingSnackBar.e;
                        View e = oliveSection7.c.e();
                        Intrinsics.checkNotNullParameter(e, "view");
                        Intrinsics.checkNotNullParameter(str, "text");
                        Context context = e.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(e, "view");
                        Intrinsics.checkNotNullParameter(str, "text");
                        BlockingSnackBar blockingSnackBar = new BlockingSnackBar((ViewGroup) e);
                        if (blockingSnackBar.b == null) {
                            blockingSnackBar.b = COUISnackBar.make(blockingSnackBar, str, 4000, i);
                        }
                        COUISnackBar cOUISnackBar2 = blockingSnackBar.b;
                        if (cOUISnackBar2 != null) {
                            cOUISnackBar2.setOnStatusChangeListener(new com.oplus.gallery.foundation.ui.widget.a(blockingSnackBar));
                        }
                        String string = blockingSnackBar.getResources().getString(R$string.picture3d_editor_olive_export_immediate_look);
                        if (!(string == null || (cOUISnackBar = blockingSnackBar.b) == null)) {
                            cOUISnackBar.setOnAction(string, oliveSection7.R);
                        }
                        blockingSnackBar.setOnStatusChangeListener(new f2e(oliveSection7));
                        if (blockingSnackBar.b == null) {
                            blockingSnackBar.f14026a.removeView(blockingSnackBar);
                        } else {
                            blockingSnackBar.setVisibility(0);
                            blockingSnackBar.bringToFront();
                            COUISnackBar cOUISnackBar3 = blockingSnackBar.b;
                            if (cOUISnackBar3 != null) {
                                cOUISnackBar3.show();
                            }
                        }
                        oliveSection7.Q = blockingSnackBar;
                        return;
                    }
                    return;
                case 8:
                    OliveSection oliveSection8 = this.this$0;
                    doj doj7 = OliveSection.j0;
                    oliveSection8.M0(w3e, true);
                    return;
                case 9:
                    OliveSection oliveSection9 = this.this$0;
                    doj doj8 = OliveSection.j0;
                    if (oliveSection9.L0()) {
                        nd6.e(oliveSection9.e, true, 300, null);
                        nd6.e(oliveSection9.I0(), true, 300, new znk(oliveSection9));
                        return;
                    }
                    return;
                case 10:
                    OliveSection oliveSection10 = this.this$0;
                    doj doj9 = OliveSection.j0;
                    if (oliveSection10.L0() && oliveSection10.A0().u == OLiveSlowMotionState.CLOSED) {
                        oliveSection10.x0(OLiveSlowMotionState.OPEN);
                        return;
                    }
                    return;
                default:
                    kg8.H("OliveSection", 3, new b(w3e));
                    return;
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class q extends Lambda implements Function0<f> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final f invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            vpa vpa = oliveSection.j;
            return new f(vpa, (mpa) han.b(vpa, "VideoEditVM/OliveVideoEngine"), this.this$0.Z);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class r extends Lambda implements Function0<OLiveRecommendLayout> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public r(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveRecommendLayout invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            return (OLiveRecommendLayout) oliveSection.I0().findViewById(R$id.olive_edit_olive_recommend_container);
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class s extends Lambda implements Function0<OLiveThumbnailSeekBar> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(OliveSection oliveSection) {
            super(0);
            this.this$0 = oliveSection;
        }

        @Override // kotlin.jvm.functions.Function0
        public final OLiveThumbnailSeekBar invoke() {
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            OLiveThumbnailSeekBar oLiveThumbnailSeekBar = (OLiveThumbnailSeekBar) oliveSection.I0().findViewById(R$id.olive_edit_thumbnail_container);
            oLiveThumbnailSeekBar.setOLiveThumbnailAdapter(this.this$0.H);
            return oLiveThumbnailSeekBar;
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class t extends Lambda implements Function1<a, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(a aVar) {
            invoke(aVar);
            return Unit.INSTANCE;
        }

        public final void invoke(a aVar) {
            int i;
            int i2;
            Number number;
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(aVar, "it");
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            oliveSection.getClass();
            cdj a2 = aVar.a();
            BaseActivity baseActivity = oliveSection.f;
            Resources resources = baseActivity.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            int h = aVar.h(resources);
            kg8.c("OliveSection", 3, new x1e(aVar, a2, h));
            oliveSection.H0().getLayoutParams().width = oliveSection.E0().f();
            oliveSection.H0().requestLayout();
            RelativeLayout relativeLayout = (RelativeLayout) oliveSection.v.getValue();
            Intrinsics.checkNotNull(relativeLayout, "null cannot be cast to non-null type android.widget.RelativeLayout");
            relativeLayout.getLayoutParams().width = h;
            relativeLayout.requestLayout();
            ViewGroup.LayoutParams layoutParams = oliveSection.I0().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            if (!oliveSection.F0() || oliveSection.A0().u == OLiveSlowMotionState.CLOSED) {
                a E0 = oliveSection.E0();
                Resources resources2 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                i = E0.k(resources2);
            } else {
                a E02 = oliveSection.E0();
                Resources resources3 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources3, "getResources(...)");
                i = E02.e(resources3);
            }
            layoutParams2.bottomMargin = i;
            oliveSection.I0().requestLayout();
            ViewGroup.LayoutParams layoutParams3 = oliveSection.G0().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) layoutParams3;
            if (oliveSection.A0().u == OLiveSlowMotionState.CLOSED) {
                a E03 = oliveSection.E0();
                Resources resources4 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources4, "getResources(...)");
                i2 = E03.l(resources4);
            } else {
                a E04 = oliveSection.E0();
                Resources resources5 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources5, "getResources(...)");
                i2 = E04.c(resources5);
            }
            layoutParams4.bottomMargin = i2;
            OLiveSlowMotionBar G0 = oliveSection.G0();
            ViewGroup.LayoutParams layoutParams5 = G0.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams5, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams5).width = h;
            G0.requestLayout();
            OLiveSlowMotionBar G02 = oliveSection.G0();
            G02.getClass();
            Intrinsics.checkNotNullParameter(a2, "scale");
            G02.setScaleX(a2.f2741a);
            float f = a2.b;
            G02.setScaleY(f);
            oliveSection.D0().f(a2);
            oliveSection.D0().e(a2);
            Lazy lazy = oliveSection.y;
            OLiveMaskView oLiveMaskView = (OLiveMaskView) lazy.getValue();
            oLiveMaskView.getClass();
            Intrinsics.checkNotNullParameter(a2, "scale");
            Resources resources6 = oLiveMaskView.getContext().getResources();
            int i3 = com.oplus.gallery.photoeditor.R$dimen.olive_edit_thumbnail_container_height;
            int dimensionPixelSize = resources6.getDimensionPixelSize(i3);
            float f2 = a2.f2741a;
            oLiveMaskView.setScaleX(f2);
            oLiveMaskView.setScaleY(f);
            float f3 = ((float) 1) - f2;
            oLiveMaskView.setTranslationY(-((((float) dimensionPixelSize) * f3) / ((float) 2)));
            OLiveMaskView oLiveMaskView2 = (OLiveMaskView) lazy.getValue();
            oLiveMaskView2.getClass();
            Intrinsics.checkNotNullParameter(a2, "scale");
            int dimensionPixelSize2 = oLiveMaskView2.getContext().getResources().getDimensionPixelSize(i3);
            int dimensionPixelSize3 = oLiveMaskView2.getContext().getResources().getDimensionPixelSize(com.oplus.gallery.photoeditor.R$dimen.olive_edit_thumbnail_container_margin_bottom);
            if (f == 1.0f) {
                number = Integer.valueOf(dimensionPixelSize3);
            } else {
                number = Float.valueOf(-(f3 * ((float) dimensionPixelSize2)));
            }
            ViewGroup.LayoutParams layoutParams6 = oLiveMaskView2.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams7 = layoutParams6 instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams6 : null;
            if (layoutParams7 != null) {
                layoutParams7.setMargins(layoutParams7.leftMargin, layoutParams7.topMargin, layoutParams7.rightMargin, number.intValue());
            }
            kg8.c("OliveSection", 3, r1e.INSTANCE);
            OLiveThumbnailSeekBar D0 = oliveSection.D0();
            s1e s1e = new s1e(oliveSection, true);
            D0.getClass();
            Intrinsics.checkNotNullParameter(s1e, Constants.METHOD_CALLBACK);
            D0.post(new gp3(1, D0, s1e));
            OLiveStatusLayout oLiveStatusLayout = oliveSection.z;
            if (oLiveStatusLayout != null) {
                oLiveStatusLayout.setOnClickListener(null);
            }
            View view = oliveSection.d;
            if (!(view == null || (viewGroup = oliveSection.e) == null)) {
                viewGroup.removeView(view);
            }
            View inflate = oliveSection.n0().inflate(oliveSection.A, oliveSection.e, false);
            oliveSection.d = inflate;
            if (inflate != null) {
                ViewGroup viewGroup2 = oliveSection.e;
                if (viewGroup2 != null) {
                    viewGroup2.addView(inflate);
                }
                oliveSection.J0();
            }
            OLiveSlowMotionBar G03 = oliveSection.G0();
            OLiveSlowMotionState oLiveSlowMotionState = oliveSection.A0().u;
            float f4 = oliveSection.A0().x;
            float f5 = ((float) oliveSection.A0().z) / ((float) oliveSection.A0().y);
            float f6 = ((float) oliveSection.A0().A) / ((float) oliveSection.A0().y);
            G03.getClass();
            Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "state");
            int i4 = OLiveSlowMotionBar.a.f14905a[oLiveSlowMotionState.ordinal()];
            RangeBarView rangeBarView = G03.f14904a;
            if (i4 == 1) {
                rangeBarView.b(Event.TO_LOADING);
            } else if (i4 == 2) {
                rangeBarView.setSelectedAreaRate(f4);
                rangeBarView.b(Event.LOAD_SUCCESS);
                rangeBarView.c(f5, f6);
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class u extends Lambda implements Function1<z86, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(z86 z86) {
            invoke(z86);
            return Unit.INSTANCE;
        }

        public final void invoke(z86 z86) {
            Intrinsics.checkNotNullParameter(z86, "it");
            OliveSection oliveSection = this.this$0;
            doj doj = OliveSection.j0;
            oliveSection.K0();
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class v implements iqd {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveSection f14855a;

        public v(OliveSection oliveSection) {
            this.f14855a = oliveSection;
        }

        @Override // com.oplus.aiunit.vision.iqd
        public final void a(boolean z) {
            OliveSection oliveSection = this.f14855a;
            gmd<Unit> gmd = oliveSection.Y;
            if (gmd != null) {
                gmd.a(new w3e(OliveBeanId.OLIVE_SOUND_STATUS, 0, false, z, null, 0, 0, -524290));
            }
            oliveSection.R0();
        }

        @Override // com.oplus.aiunit.vision.iqd
        public final void b(boolean z) {
            doj doj = OliveSection.j0;
            OliveSection oliveSection = this.f14855a;
            if (!z) {
                oliveSection.R0();
            }
            oliveSection.U0(z);
            oliveSection.T0(z);
            gmd<Unit> gmd = oliveSection.Y;
            if (gmd != null) {
                gmd.a(new w3e(OliveBeanId.OLIVE_ENABLE_STATUS, 0, z, false, null, 0, 0, -262146));
            }
            if (!z) {
                oliveSection.x0(OLiveSlowMotionState.CLOSED);
            }
        }

        @Override // com.oplus.aiunit.vision.iqd
        public final void c(OLiveSlowMotionState oLiveSlowMotionState) {
            Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "slowMotionState");
            doj doj = OliveSection.j0;
            this.f14855a.x0(oLiveSlowMotionState);
        }

        @Override // com.oplus.aiunit.vision.iqd
        public final void d() {
            OperateType operateType = OperateType.EXPORT;
            doj doj = OliveSection.j0;
            this.f14855a.z0(operateType, true);
        }

        @Override // com.oplus.aiunit.vision.iqd
        public final void e() {
            OliveSection oliveSection = this.f14855a;
            if (!oliveSection.G) {
                oliveSection.z0(OperateType.COVER, true);
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class w extends Lambda implements Function0<String> {
        final /* synthetic */ w3e $bean;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public w(w3e w3e) {
            super(0);
            this.$bean = w3e;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("onSlowMotionChange: ");
            w3e w3e = this.$bean;
            sb.append("(id=" + w3e.f11542a + ", slowMotionState=" + w3e.u + ", slowDurationUs=" + w3e.y + ", slowMotionStartUs=" + w3e.z + ", shouldShowSlowButton=" + w3e.F + ", slowMotionEndUs=" + w3e.A + ") ");
            return sb.toString();
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class x extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.b, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.preview.b $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
                super(0);
                this.$it = bVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "previewLongPressStateObserver " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public x(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            invoke(bVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.b bVar) {
            Intrinsics.checkNotNullParameter(bVar, "it");
            kg8.x("OliveSection", 3, new a(bVar));
            if (bVar instanceof b.a) {
                OliveSection oliveSection = this.this$0;
                float f = ((b.a) bVar).f14982a.x;
                if (oliveSection.P) {
                    kg8.c("OliveSection", 3, d2e.INSTANCE);
                } else {
                    w3e w3e = (w3e) han.b(oliveSection.j, "OliveVM/UiState");
                    if (w3e != null && w3e.s && !w3e.p) {
                        VibratorUtils.d(oliveSection.f, VibratorUtils.EffectType.VIBRATE_TYPE_WEAK, false);
                        oliveSection.N0();
                    }
                }
                OLiveEditorTracker.OLivePlayType oLivePlayType = OLiveEditorTracker.OLivePlayType.LONG_PRESS_PHOTO_EDIT_SECOND_LEVEL;
                Intrinsics.checkNotNullParameter(oLivePlayType, "playType");
                Job unused = BuildersKt__Builders_commonKt.launch$default(vnm.f11351a, null, null, new com.oplus.gallery.photoeditor.track.a(oLivePlayType, null), 3, null);
            } else if (bVar instanceof b.C0955b) {
                OliveSection oliveSection2 = this.this$0;
                doj doj = OliveSection.j0;
                oliveSection2.R0();
            }
        }
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class y extends Lambda implements Function1<com.oplus.gallery.photoeditor.editingvvm.preview.h, Unit> {
        final /* synthetic */ OliveSection this$0;

        /* compiled from: OliveSection.kt */
        /* loaded from: classes10.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ com.oplus.gallery.photoeditor.editingvvm.preview.h $it;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
                super(0);
                this.$it = hVar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "previewSingleTapStateObserver " + this.$it;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public y(OliveSection oliveSection) {
            super(1);
            this.this$0 = oliveSection;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
            invoke(hVar);
            return Unit.INSTANCE;
        }

        public final void invoke(com.oplus.gallery.photoeditor.editingvvm.preview.h hVar) {
            Intrinsics.checkNotNullParameter(hVar, "it");
            kg8.x("OliveSection", 3, new a(hVar));
            if (hVar instanceof h.b) {
                OliveSection oliveSection = this.this$0;
                doj doj = OliveSection.j0;
                oliveSection.R0();
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public OliveSection(ala<EditingFragment, EditingVM> ala) {
        super(ala);
        Intrinsics.checkNotNullParameter(ala, "sectionBus");
        this.q = LazyKt.lazy(new e(ala));
        this.s = LazyKt.lazy(new k0(ala, this));
        this.t = LazyKt.lazy(new f0(ala, this));
        this.u = LazyKt.lazy(new i0(ala, this));
        this.U = LazyKt.lazy(new e0(this, ala));
    }

    public final w3e A0() {
        w3e w3e = (w3e) han.b(this.j, "OliveVM/UiState");
        if (w3e == null) {
            return new w3e(null, 0, false, false, null, 0, 0, -1);
        }
        return w3e;
    }

    public final f B0() {
        return (f) this.r.getValue();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final int C(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "config");
        if (kw6.t(bVar)) {
            return R$layout.olive_edit_status_layout_landscape;
        }
        return R$layout.olive_edit_status_layout;
    }

    public final OLiveRecommendLayout C0() {
        return (OLiveRecommendLayout) this.x.getValue();
    }

    public final OLiveThumbnailSeekBar D0() {
        return (OLiveThumbnailSeekBar) this.w.getValue();
    }

    public final a E0() {
        a aVar = (a) han.b(this.j, "OliveVM/UiConfig");
        if (aVar == null) {
            return a.C0935a.a(this.f.k());
        }
        return aVar;
    }

    public final boolean F0() {
        if (!((Boolean) this.X.getValue()).booleanValue() || !A0().F) {
            return false;
        }
        return true;
    }

    public final OLiveSlowMotionBar G0() {
        return (OLiveSlowMotionBar) this.t.getValue();
    }

    public final View H0() {
        return (View) this.u.getValue();
    }

    public final View I0() {
        return (View) this.s.getValue();
    }

    public final void J0() {
        int i2;
        boolean z2;
        int i3;
        OLiveStatusLayout oLiveStatusLayout = (OLiveStatusLayout) this.c.e().findViewById(R$id.olive_status);
        this.z = oLiveStatusLayout;
        if (oLiveStatusLayout != null) {
            oLiveStatusLayout.setOLiveStatusChangeListener(this.S);
        }
        boolean e2 = bq4.e("feature_is_support_olive_extract_uhdr_frame", false, 6);
        OLiveStatusLayout oLiveStatusLayout2 = this.z;
        if (oLiveStatusLayout2 != null) {
            boolean z3 = A0().s;
            boolean z4 = A0().t;
            OLiveSlowMotionState oLiveSlowMotionState = A0().u;
            boolean F0 = F0();
            int i4 = A0().v;
            Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "slowMotionState");
            oLiveStatusLayout2.g = z3;
            oLiveStatusLayout2.h = z4;
            oLiveStatusLayout2.l = oLiveSlowMotionState;
            OliveStatusView oliveStatusView = oLiveStatusLayout2.b;
            if (z3) {
                oliveStatusView.b(0, 17);
            } else {
                oliveStatusView.b(18, 36);
            }
            OliveStatusView oliveStatusView2 = oLiveStatusLayout2.c;
            if (z4) {
                oliveStatusView2.b(0, 17);
            } else {
                oliveStatusView2.b(18, 36);
            }
            int i5 = 8;
            if (e2) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            oLiveStatusLayout2.f.setVisibility(i3);
            if (F0) {
                i5 = 0;
            }
            OliveStatusView oliveStatusView3 = oLiveStatusLayout2.d;
            oliveStatusView3.setVisibility(i5);
            int i6 = OLiveStatusLayout.b.f14908a[oLiveSlowMotionState.ordinal()];
            if (i6 == 1) {
                String string = oLiveStatusLayout2.getResources().getString(R$string.photoeditorpage_olive_slow_motion_off);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                oliveStatusView3.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string);
            } else if (i6 == 2) {
                String string2 = oLiveStatusLayout2.getResources().getString(R$string.photoeditorpage_olive_slow_motion_on);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                oliveStatusView3.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string2);
            } else if (i6 == 3) {
                oLiveStatusLayout2.a(i4);
            }
            oLiveStatusLayout2.b();
        }
        U0(A0().s);
        T0(A0().s);
        OLiveStatusLayout oLiveStatusLayout3 = this.z;
        if (oLiveStatusLayout3 != null) {
            a E0 = E0();
            Resources resources = this.f.getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            Intrinsics.checkNotNullParameter(E0, "oliveUiConfig");
            Intrinsics.checkNotNullParameter(resources, "resources");
            LinearLayout linearLayout = oLiveStatusLayout3.f14906a;
            int i7 = 0;
            for (View view : ViewGroupKt.getChildren(linearLayout)) {
                if (view.getVisibility() == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && (i7 = i7 + 1) < 0) {
                    CollectionsKt.throwCountOverflow();
                }
            }
            if (i7 >= 5) {
                i2 = E0.n(resources);
            } else if (i7 >= 4) {
                i2 = E0.o(resources);
            } else {
                i2 = E0.m(resources);
            }
            IntRange until = RangesKt.until(1, linearLayout.getChildCount());
            if (oLiveStatusLayout3.k == 1) {
                zln.k(linearLayout, until, 0, i2, 26);
            } else {
                zln.k(linearLayout, until, i2, 0, 28);
            }
        }
    }

    public final void K0() {
        cbh Q;
        e1b k2;
        cbh Q2;
        f B0 = B0();
        f fVar = new Function1<Long, Unit>(this) { // from class: com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection.f
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l2) {
                invoke(l2.longValue());
                return Unit.INSTANCE;
            }

            public final void invoke(long j2) {
                OliveSection oliveSection = (OliveSection) this.receiver;
                doj doj = OliveSection.j0;
                oliveSection.getClass();
                kg8.c("OliveSection", 3, new b2e(j2));
                if (oliveSection.D) {
                    oliveSection.B0().a(false);
                    oliveSection.D = false;
                }
            }
        };
        mpa mpa = B0.b;
        if (!(mpa == null || (Q2 = mpa.Q()) == null)) {
            Q2.f = fVar;
        }
        f B02 = B0();
        g gVar = new g(this);
        mpa mpa2 = B02.b;
        if (!(mpa2 == null || (k2 = mpa2.k()) == null)) {
            k2.n(gVar);
        }
        f B03 = B0();
        h hVar = new h(this);
        mpa mpa3 = B03.b;
        if (!(mpa3 == null || (Q = mpa3.Q()) == null)) {
            Q.g = hVar;
        }
        D0().setPlayListener(new i(this));
        gmd<Unit> gmd = this.Y;
        if (gmd != null) {
            gmd.a(new w3e(OliveBeanId.RECOVER, 0, false, false, null, 0, 0, -2));
        }
        Job unused = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), null, null, new j(this, null), 3, null);
    }

    public final boolean L0() {
        return ((Boolean) this.i0.getValue()).booleanValue();
    }

    public final void M0(w3e w3e, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        boolean z11;
        if (F0()) {
            kg8.c("OliveSection", 3, new w(w3e));
            OLiveStatusLayout oLiveStatusLayout = this.z;
            boolean z12 = false;
            if (oLiveStatusLayout != null) {
                OLiveSlowMotionState oLiveSlowMotionState = w3e.u;
                Intrinsics.checkNotNullParameter(oLiveSlowMotionState, "state");
                if (oLiveStatusLayout.l != oLiveSlowMotionState) {
                    int i2 = OLiveStatusLayout.b.f14908a[oLiveSlowMotionState.ordinal()];
                    OliveStatusView oliveStatusView = oLiveStatusLayout.d;
                    if (i2 == 1) {
                        String string = oLiveStatusLayout.getResources().getString(R$string.photoeditorpage_olive_slow_motion_off);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        oliveStatusView.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string);
                    } else if (i2 == 2) {
                        String string2 = oLiveStatusLayout.getResources().getString(R$string.photoeditorpage_olive_slow_motion_on);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        oliveStatusView.setText$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(string2);
                    }
                    if (oLiveStatusLayout.l == OLiveSlowMotionState.OPENING && oLiveSlowMotionState == OLiveSlowMotionState.OPEN) {
                        oLiveStatusLayout.l = oLiveSlowMotionState;
                    } else {
                        oLiveStatusLayout.l = oLiveSlowMotionState;
                        if (oLiveStatusLayout.g) {
                            if (oLiveSlowMotionState == OLiveSlowMotionState.CLOSED) {
                                if (oliveStatusView.b) {
                                    z11 = oliveStatusView.f14917a.isAnimating();
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    if (oliveStatusView.b) {
                                        oliveStatusView.f14917a.pauseAnimation();
                                    }
                                    oliveStatusView.b(0, 17);
                                    oliveStatusView.setProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease(1.0f - oliveStatusView.getProgress$photoeditorpage_opporealmeDeviceallDomesticApilevelallRelease());
                                }
                            }
                            if (oliveStatusView.b) {
                                oliveStatusView.f14917a.playAnimation();
                            }
                        }
                    }
                }
            }
            OLiveSlowMotionState oLiveSlowMotionState2 = w3e.u;
            OLiveSlowMotionState oLiveSlowMotionState3 = OLiveSlowMotionState.OPENING;
            if (oLiveSlowMotionState2 == oLiveSlowMotionState3) {
                OLiveStatusLayout oLiveStatusLayout2 = this.z;
                if (oLiveStatusLayout2 != null) {
                    oLiveStatusLayout2.a(w3e.v);
                }
            } else if (oLiveSlowMotionState2 == OLiveSlowMotionState.CLOSED) {
                int i3 = w3e.B;
                if (i3 != ErrorCode.kErrorNone.value()) {
                    vpa vpa = this.j;
                    if (i3 == 1) {
                        han.e(vpa, "NotificationVM/NotificationAction", new NotificationAction.ToastAction(Integer.valueOf(R$string.photoeditorpage_olive_slow_motion_failed), null, null, 6));
                    } else {
                        if (i3 == ErrorCode.kErrorNoInternet.value() || i3 == 800012) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5) {
                            han.e(vpa, "NotificationVM/NotificationAction", new ckd(new g2e()));
                        } else {
                            if (i3 == ErrorCode.KErrorNetworkUnavailable.value() || i3 == ErrorCode.kErrorTimeOut.value()) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (!z6 && i3 != 103) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (!z7 && i3 != 3000502) {
                                z8 = false;
                            } else {
                                z8 = true;
                            }
                            if (!z8 && i3 != 800006) {
                                z9 = false;
                            } else {
                                z9 = true;
                            }
                            if (z9) {
                                if (NetworkMonitor.c()) {
                                    P0(R$string.picture3d_editor_text_network_error);
                                } else {
                                    han.e(vpa, "NotificationVM/NotificationAction", new ckd(new g2e()));
                                }
                            } else if (i3 == 800013) {
                                han.e(vpa, "NotificationVM/NotificationAction", vb.a(new j2e()));
                            } else if (i3 == 429) {
                                P0(R$string.picture3d_editor_text_function_is_too_many_people_using);
                            } else if (i3 == 3000429) {
                                P0(R$string.picture3d_editor_text_function_use_frequently_tips);
                            } else {
                                if (i3 == 3000600 || i3 == 3000603) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                if (!z10) {
                                    P0(R$string.photoeditorpage_olive_slow_motion_failed);
                                } else if (bq4.e("is_region_cn", false, 6)) {
                                    P0(R$string.photoeditorpage_ai_service_not_support_picture);
                                } else {
                                    P0(R$string.picture3d_editor_text_unified_show_refuse_copywriting_oversea);
                                }
                            }
                        }
                    }
                }
            } else if (oLiveSlowMotionState2 == OLiveSlowMotionState.OPEN) {
                B0().a(true);
                R0();
            }
            OLiveSlowMotionBar G0 = G0();
            OLiveSlowMotionState oLiveSlowMotionState4 = w3e.u;
            float f2 = w3e.x;
            float f3 = (float) w3e.y;
            float f4 = ((float) w3e.z) / f3;
            float f5 = ((float) w3e.A) / f3;
            G0.getClass();
            Intrinsics.checkNotNullParameter(oLiveSlowMotionState4, "state");
            int i4 = OLiveSlowMotionBar.a.f14905a[oLiveSlowMotionState4.ordinal()];
            RangeBarView rangeBarView = G0.f14904a;
            if (i4 == 1) {
                rangeBarView.b(Event.TO_LOADING);
            } else if (i4 == 2) {
                rangeBarView.setSelectedAreaRate(f2);
                rangeBarView.b(Event.LOAD_SUCCESS);
                rangeBarView.c(f4, f5);
            } else if (i4 == 3) {
                rangeBarView.b(Event.CLOSE);
            }
            g gVar = (g) this.U.getValue();
            OLiveSlowMotionState oLiveSlowMotionState5 = w3e.u;
            gVar.getClass();
            Intrinsics.checkNotNullParameter(oLiveSlowMotionState5, "state");
            OLiveSlowMotionState oLiveSlowMotionState6 = gVar.f;
            if (!(oLiveSlowMotionState5 == oLiveSlowMotionState6 && oLiveSlowMotionState5 == oLiveSlowMotionState3)) {
                if (oLiveSlowMotionState6 == oLiveSlowMotionState3 && oLiveSlowMotionState5 == OLiveSlowMotionState.OPEN) {
                    gVar.f = oLiveSlowMotionState5;
                } else {
                    gVar.f = oLiveSlowMotionState5;
                    ValueAnimator valueAnimator = gVar.h;
                    if (valueAnimator.isRunning()) {
                        valueAnimator.cancel();
                    }
                    int i5 = g.a.f14886a[gVar.f.ordinal()];
                    long j2 = 733;
                    OLiveSlowMotionBar oLiveSlowMotionBar = gVar.e;
                    if (i5 == 1 || i5 == 2) {
                        if (oLiveSlowMotionBar.getVisibility() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            if (!z2) {
                                j2 = 0;
                            }
                            valueAnimator.setDuration(j2);
                            valueAnimator.start();
                        }
                    } else if (i5 == 3) {
                        if (oLiveSlowMotionBar.getVisibility() == 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (z4) {
                            if (!z2) {
                                j2 = 0;
                            }
                            valueAnimator.setDuration(j2);
                            valueAnimator.reverse();
                        }
                    }
                }
            }
            if (w3e.u != oLiveSlowMotionState3) {
                z12 = true;
            }
            O0(z12);
        }
    }

    public final void N0() {
        boolean z2;
        cbh Q;
        cbh Q2;
        cbh Q3;
        if (!e8k.g()) {
            if (this.c0 != null) {
                kg8.b("OliveSection", 3, "[playVideo] SubmitCoverToPipelineJob not complete, return");
                return;
            }
            mpa mpa = B0().b;
            if (mpa == null || (Q3 = mpa.Q()) == null || !Q3.n()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                this.V = true;
                f B0 = B0();
                mpa mpa2 = B0.b;
                if (mpa2 != null && (Q2 = mpa2.Q()) != null) {
                    Q2.n0(new g1e(B0));
                    return;
                }
                return;
            }
            han.e(this.j, "StickerVM/CheckPlayVideoFpsAndProxy", Boolean.TRUE);
            f B02 = B0();
            mpa mpa3 = B02.b;
            if (!(mpa3 == null || (Q = mpa3.Q()) == null)) {
                Q.n0(new g1e(B02));
            }
            D0().b.setDrawPlayPos(true);
            OLiveStatusLayout oLiveStatusLayout = this.z;
            if (oLiveStatusLayout != null) {
                oLiveStatusLayout.setOliveSetCoverViewEnable(false);
            }
            OLiveStatusLayout oLiveStatusLayout2 = this.z;
            if (oLiveStatusLayout2 != null) {
                oLiveStatusLayout2.setOliveExportPhotoViewEnable(false);
            }
        }
    }

    public final void O0(boolean z2) {
        bge bge;
        vpa vpa = this.j;
        bge bge2 = (bge) han.b(vpa, "OperatingVM/OperatingViewState");
        if (bge2 != null) {
            if (L0()) {
                bge = bge.a(bge2, 0, 0, 0, 0, 0, 0, 0, l22.g(bge2.h, z2, true), 0, 0, 0, 0, 0, 0, 0, 0, 65407);
            } else {
                bge = bge.a(bge2, 0, 0, 0, 0, 0, 0, l22.g(bge2.g, z2, true), 0, 0, 0, 0, 0, 0, 0, 0, 0, 65471);
            }
            han.e(vpa, "OperatingVM/OperatingViewState", bge);
        }
    }

    public final void P0(@StringRes int i2) {
        han.e(this.j, "NotificationVM/NotificationAction", new NotificationAction.b(this.f.getString(i2), null, Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_retry), Integer.valueOf(com.oplus.gallery.basebiz.R$string.common_runtime_permission_runtime_cancel), new z(this), 155));
    }

    public final boolean Q0(long j2, Bitmap bitmap, Bitmap bitmap2) {
        boolean z2;
        kg8.c("OliveSection", 3, new a0(j2, bitmap));
        if (j2 < 0 || bitmap == null || bitmap.isRecycled()) {
            return false;
        }
        w3e w3e = (w3e) han.b(this.j, "OliveVM/UiState");
        if (w3e == null || w3e.f != j2) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (!z2 && !this.O) {
            kg8.H("OliveSection", 3, new b0(w3e, j2));
            return false;
        } else if (this.c0 != null) {
            kg8.H("OliveSection", 3, c0.INSTANCE);
            return false;
        } else {
            this.c0 = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.f), tfj.i(Dispatchers.INSTANCE).getImmediate(), null, new d0(bitmap, bitmap2, this, j2, System.currentTimeMillis(), null), 2, null);
            return true;
        }
    }

    public final void R0() {
        cbh Q;
        mpa mpa = B0().b;
        if (!(mpa == null || (Q = mpa.Q()) == null)) {
            Q.X();
        }
        this.P = false;
        w3e w3e = (w3e) han.b(this.j, "OliveVM/UiState");
        if (w3e == null) {
            return;
        }
        if (w3e.f != w3e.b || w3e.p) {
            this.F = true;
            OLiveThumbnailSeekBar D0 = D0();
            long j2 = w3e.b;
            OLiveTrimView oLiveTrimView = D0.b;
            oLiveTrimView.l(j2);
            oLiveTrimView.k(false);
            return;
        }
        kg8.c("OliveSection", 3, h0.INSTANCE);
        y0(w3e.b);
    }

    public final void S0(boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        w3e w3e = (w3e) han.b(this.j, "OliveVM/UiState");
        if (w3e != null) {
            Float valueOf = Float.valueOf((float) w3e.g);
            boolean z6 = true;
            if (valueOf.floatValue() > 0.0f) {
                z4 = true;
            } else {
                z4 = false;
            }
            Float f2 = null;
            if (!z4) {
                valueOf = null;
            }
            if (valueOf != null) {
                float floatValue = valueOf.floatValue();
                Float valueOf2 = Float.valueOf(((float) w3e.f) / floatValue);
                float floatValue2 = valueOf2.floatValue();
                if (!z2 || floatValue2 < 0.0f || floatValue2 > 1.0f) {
                    z5 = false;
                } else {
                    z5 = true;
                }
                if (!z5) {
                    valueOf2 = null;
                }
                if (valueOf2 != null) {
                    D0().c(E0(), valueOf2.floatValue(), new r2e(this));
                    valueOf2.floatValue();
                } else {
                    kg8.H("OliveSection", 3, new s2e(z2));
                }
                Float valueOf3 = Float.valueOf(((float) w3e.e) / floatValue);
                float floatValue3 = valueOf3.floatValue();
                if (!z3 || floatValue3 < 0.0f || floatValue3 > 1.0f) {
                    z6 = false;
                }
                if (z6) {
                    f2 = valueOf3;
                }
                if (f2 != null) {
                    D0().c(E0(), f2.floatValue(), new t2e(this));
                    f2.floatValue();
                    return;
                }
                kg8.H("OliveSection", 3, new u2e(z3));
                return;
            }
            kg8.H("OliveSection", 3, v2e.INSTANCE);
        }
    }

    public final void T0(boolean z2) {
        G0().setMaskViewVisible(!z2);
        if (z2) {
            G0().setSlowMotionViewAlpha(1.0f);
        } else {
            G0().setSlowMotionViewAlpha(0.3f);
        }
    }

    public final void U0(boolean z2) {
        ((OLiveMaskView) this.y.getValue()).setMaskViewVisible(!z2);
        if (z2) {
            C0().setAlpha(1.0f);
            D0().setAlpha(1.0f);
            return;
        }
        C0().setAlpha(0.3f);
        D0().setAlpha(0.3f);
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.aiunit.vision.h9a
    public final void b0(BaseActivity baseActivity, int i2, pd6 pd6) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(pd6, "config");
        super.b0(baseActivity, i2, pd6);
        this.A = i2;
        gmd<Unit> gmd = this.a0;
        if (gmd != null) {
            gmd.a(pd6.f8441a);
        }
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int j0() {
        return com.oplus.gallery.photoeditor.R$dimen.picture3d_olive_container_bar_height;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int k0() {
        return R$id.toolbar_container;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection
    public final int l0() {
        return com.oplus.gallery.photoeditor.R$dimen.picture3d_olive_container_bar_width;
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onCreate() {
        RelativeLayout.LayoutParams layoutParams;
        RelativeLayout.LayoutParams layoutParams2;
        int i2;
        super.onCreate();
        qi8.d("OliveSection.onCreate");
        vpa vpa = this.j;
        this.Y = han.h(vpa, "OliveVM/UiState", this.d0);
        this.Z = han.k(vpa, "PreviewVM/ShowOliveVideo");
        this.a0 = han.k(vpa, "OliveVM/UpdateUiConfig");
        this.b0 = han.k(vpa, "OliveVM/SubmitCoverToPipeline");
        han.l(vpa, "OliveVM/UiConfig", this.e0);
        han.l(vpa, "PreviewVM/LongPressState", this.f0);
        han.l(vpa, "PreviewVM/SingleTapState", this.h0);
        han.l(vpa, "NotificationVM/NotificationAction", this.g0);
        if (L0()) {
            ViewGroup viewGroup = this.e;
            if (viewGroup != null) {
                viewGroup.setAlpha(0.0f);
            }
        } else {
            nd6.e(this.e, true, 300, null);
        }
        ViewGroup.LayoutParams layoutParams3 = I0().getLayoutParams();
        if (layoutParams3 instanceof RelativeLayout.LayoutParams) {
            layoutParams = (RelativeLayout.LayoutParams) layoutParams3;
        } else {
            layoutParams = null;
        }
        if (layoutParams != null) {
            layoutParams.addRule(2, R$id.title_bar_container);
            boolean F0 = F0();
            BaseActivity baseActivity = this.f;
            if (!F0 || A0().u == OLiveSlowMotionState.CLOSED) {
                a E0 = E0();
                Resources resources = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
                layoutParams.bottomMargin = E0.k(resources);
            } else {
                a E02 = E0();
                Resources resources2 = baseActivity.getResources();
                Intrinsics.checkNotNullExpressionValue(resources2, "getResources(...)");
                layoutParams.bottomMargin = E02.e(resources2);
            }
        }
        View I0 = I0();
        Intrinsics.checkNotNullExpressionValue(I0, "<get-toolbarLayout>(...)");
        f0(I0, null);
        if (L0()) {
            I0().setAlpha(0.0f);
        } else {
            nd6.e(I0(), true, 300, null);
        }
        ViewGroup.LayoutParams layoutParams4 = H0().getLayoutParams();
        if (layoutParams4 instanceof RelativeLayout.LayoutParams) {
            layoutParams2 = (RelativeLayout.LayoutParams) layoutParams4;
        } else {
            layoutParams2 = null;
        }
        if (layoutParams2 != null) {
            layoutParams2.addRule(8, R$id.default_preview_area);
            layoutParams2.addRule(14);
            Resources resources3 = this.g;
            if (resources3 != null) {
                i2 = resources3.getDimensionPixelSize(com.oplus.gallery.photoeditor.R$dimen.photoeditorpage_olive_too_large_position_bottom);
            } else {
                i2 = 0;
            }
            layoutParams2.bottomMargin = i2;
        }
        View H0 = H0();
        Intrinsics.checkNotNullExpressionValue(H0, "<get-tooLargeTipsLayout>(...)");
        f0(H0, null);
        View H02 = H0();
        Intrinsics.checkNotNullExpressionValue(H02, "<get-tooLargeTipsLayout>(...)");
        H02.setVisibility(8);
        D0().setTrimPositionChangeListener(this.W);
        if (!L0()) {
            K0();
        } else {
            han.e(vpa, "NotificationVM/NotificationAction", new NotificationAction.f(null, false, true, 0, 0, null, null, null, false, 4077));
            han.j(vpa, "OperatingVM/ImagePack", new u(this));
            O0(false);
        }
        qi8.g();
    }

    @Override // com.oplus.gallery.photoeditor.editingvvm.BaseEditingSection, com.oplus.gallery.foundation.archv2.section.Section, com.oplus.aiunit.vision.tca
    public final void onDestroy() {
        ViewGroup viewGroup;
        cbh Q;
        cbh Q2;
        e1b k2;
        cbh Q3;
        super.onDestroy();
        kpd kpd = (kpd) this.B.getValue();
        er4 er4 = kpd.f;
        if (er4 != null) {
            er4.b();
        }
        kpd.f = null;
        gmd<Unit> gmd = this.Y;
        vpa vpa = this.j;
        han.q(vpa, "OliveVM/UiState", gmd, this.d0);
        han.s(vpa, "PreviewVM/ShowOliveVideo", this.Z);
        han.s(vpa, "OliveVM/UpdateUiConfig", this.a0);
        han.s(vpa, "OliveVM/SubmitCoverToPipeline", this.b0);
        vpa.h("OliveVM/UiConfig", this.e0);
        vpa.h("PreviewVM/LongPressState", this.f0);
        vpa.h("PreviewVM/SingleTapState", this.h0);
        vpa.h("NotificationVM/NotificationAction", this.g0);
        mpa mpa = B0().b;
        if (!(mpa == null || (Q3 = mpa.Q()) == null)) {
            Q3.f = null;
        }
        mpa mpa2 = B0().b;
        if (!(mpa2 == null || (k2 = mpa2.k()) == null)) {
            k2.n(null);
        }
        mpa mpa3 = B0().b;
        if (!(mpa3 == null || (Q2 = mpa3.Q()) == null)) {
            Q2.g = null;
        }
        mpa mpa4 = B0().b;
        if (!(mpa4 == null || (Q = mpa4.Q()) == null)) {
            Q.U0();
        }
        this.H.z();
        OLiveStatusLayout oLiveStatusLayout = this.z;
        if (oLiveStatusLayout != null) {
            oLiveStatusLayout.setOLiveStatusChangeListener(null);
        }
        OLiveThumbnailSeekBar D0 = D0();
        if (D0 != null) {
            D0.setPlayListener(null);
        }
        View I0 = I0();
        Intrinsics.checkNotNullExpressionValue(I0, "<get-toolbarLayout>(...)");
        u0(I0);
        u0(G0());
        View H0 = H0();
        Intrinsics.checkNotNullExpressionValue(H0, "<get-tooLargeTipsLayout>(...)");
        u0(H0);
        OLiveStatusLayout oLiveStatusLayout2 = this.z;
        if (oLiveStatusLayout2 != null) {
            oLiveStatusLayout2.setOnClickListener(null);
        }
        View view = this.d;
        if (!(view == null || (viewGroup = this.e) == null)) {
            viewGroup.removeView(view);
        }
        D0().setTrimPositionChangeListener(null);
        BlockingSnackBar blockingSnackBar = this.Q;
        if (blockingSnackBar != null && blockingSnackBar.isShown()) {
            blockingSnackBar.a();
        }
        ValueAnimator valueAnimator = ((g) this.U.getValue()).h;
        if (valueAnimator.isRunning()) {
            valueAnimator.cancel();
        }
        O0(true);
    }

    public final void x0(OLiveSlowMotionState oLiveSlowMotionState) {
        gmd<Unit> gmd;
        int i2 = a.f14850a[oLiveSlowMotionState.ordinal()];
        if (i2 == 1) {
            ((j3e) this.T.getValue()).a(this.f, new b(this), new c(this));
        } else if (i2 == 2 && (gmd = this.Y) != null) {
            gmd.a(new w3e(OliveBeanId.OLIVE_SLOW_MOTION, 0, false, false, OLiveSlowMotionState.CLOSED, 0, 0, -1048578));
        }
        B0().a(true);
        R0();
    }

    public final void y0(long j2) {
        B0().a(true);
        this.D = false;
        B0().b(j2, true);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b0, code lost:
        if (((java.lang.Boolean) r4.d.getValue()).booleanValue() != false) goto L_0x00b4;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void z0(com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection.OperateType r9, boolean r10) {
        /*
        // Method dump skipped, instructions count: 303
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection.z0(com.oplus.gallery.photoeditor.editingvvm.olive.OliveSection$OperateType, boolean):void");
    }

    /* compiled from: OliveSection.kt */
    /* loaded from: classes10.dex */
    public static final class z implements NotificationAction.e {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OliveSection f14856a;

        public z(OliveSection oliveSection) {
            this.f14856a = oliveSection;
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void d(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            gmd<Unit> gmd = this.f14856a.Y;
            if (gmd != null) {
                gmd.a(new w3e(OliveBeanId.OLIVE_SLOW_MOTION, 0, false, false, OLiveSlowMotionState.OPEN, 0, 0, -1048578));
            }
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void a() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void b() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void c() {
        }

        @Override // com.oplus.gallery.foundation.ui.notification.NotificationAction.e
        public final void onDismiss() {
        }
    }
}
