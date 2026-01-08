package com.oplus.gallery.business.renderer.olive;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.util.SizeF;
import android.view.SurfaceControl;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.bq4;
import com.oplus.aiunit.vision.cd2;
import com.oplus.aiunit.vision.cga;
import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.dnn;
import com.oplus.aiunit.vision.ega;
import com.oplus.aiunit.vision.gbn;
import com.oplus.aiunit.vision.hbo;
import com.oplus.aiunit.vision.hf2;
import com.oplus.aiunit.vision.k1e;
import com.oplus.aiunit.vision.k8a;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.mcn;
import com.oplus.aiunit.vision.mpd;
import com.oplus.aiunit.vision.oia;
import com.oplus.aiunit.vision.oj;
import com.oplus.aiunit.vision.p9e;
import com.oplus.aiunit.vision.pba;
import com.oplus.aiunit.vision.pha;
import com.oplus.aiunit.vision.pj;
import com.oplus.aiunit.vision.rha;
import com.oplus.aiunit.vision.tha;
import com.oplus.aiunit.vision.tpd;
import com.oplus.aiunit.vision.tx0;
import com.oplus.aiunit.vision.u4a;
import com.oplus.aiunit.vision.uja;
import com.oplus.aiunit.vision.upd;
import com.oplus.aiunit.vision.vc3;
import com.oplus.aiunit.vision.vja;
import com.oplus.aiunit.vision.wpd;
import com.oplus.aiunit.vision.wx6;
import com.oplus.aiunit.vision.xae;
import com.oplus.aiunit.vision.xsk;
import com.oplus.aiunit.vision.yba;
import com.oplus.aiunit.vision.yod;
import com.oplus.aiunit.vision.ysk;
import com.oplus.aiunit.vision.zea;
import com.oplus.aiunit.vision.zln;
import com.oplus.aiunit.vision.zsk;
import com.oplus.aiunit.vision.zv5;
import com.oplus.channel.client.utils.Constants;
import com.oplus.gallery.business.renderer.olive.OLiveRenderer;
import com.oplus.gallery.business.renderer.olive.b;
import com.oplus.gallery.framework.abilities.hardware.IScreen;
import com.oplus.gallery.framework.abilities.hardware.screen.hdr.IBrightenSession;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.oplus.gallery.olivesdk.view.OliveState;
import com.oplus.gallery.olivesdk.view.OliveView;
import com.oplus.gallery.photopager.renderer.SkImageView;
import com.oplus.gallery.standard_lib.codec.player.AVController;
import com.oplus.gallery.standard_lib.codec.player.AVPlayer;
import com.oplus.tblplayer.monitor.ErrorCode;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.LongRange;
import kotlin.ranges.RangesKt;
import org.apache.commons.io.FilenameUtils;

/* compiled from: OLiveRenderer.kt */
@SourceDebugExtension({"SMAP\nOLiveRenderer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OLiveRenderer.kt\ncom/oplus/gallery/business/renderer/olive/OLiveRenderer\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplicationKt\n+ 4 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 5 Rect.kt\nandroidx/core/graphics/RectKt\n*L\n1#1,931:1\n1#2:932\n29#3:933\n81#4:934\n337#5:935\n337#5:936\n337#5:937\n337#5:938\n337#5:939\n*S KotlinDebug\n*F\n+ 1 OLiveRenderer.kt\ncom/oplus/gallery/business/renderer/olive/OLiveRenderer\n*L\n478#1:933\n478#1:934\n761#1:935\n767#1:936\n769#1:937\n771#1:938\n780#1:939\n*E\n"})
/* loaded from: classes8.dex */
public final class OLiveRenderer extends zv5<OliveView, yod> implements u4a, uja, rha, yba, oia {
    public final Context g;
    public final zv5<View, Drawable> h;
    public final zv5<View, Drawable> i;
    public final /* synthetic */ cd2 j;
    public final String k;
    public Boolean m;
    public boolean o;
    public final OliveView p;
    public yod q;
    public Function0<String> r;
    public OliveState t;
    public OliveState u;
    public pba x;
    public boolean z;
    public int l = -1;
    public RendererState n = RendererState.NORMAL;
    public final Lazy s = LazyKt.lazy(new h(this));
    public final upd v = new upd(this);
    public final l w = new l(this);
    public final Lazy y = LazyKt.lazy(f.INSTANCE);

    /* compiled from: OLiveRenderer.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/oplus/gallery/business/renderer/olive/OLiveRenderer$RendererState;", "", "(Ljava/lang/String;I)V", "NORMAL", "CONTENT", "PRESENT", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes8.dex */
    public static final class RendererState extends Enum<RendererState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ RendererState[] $VALUES;
        public static final RendererState NORMAL = new RendererState("NORMAL", 0);
        public static final RendererState CONTENT = new RendererState("CONTENT", 1);
        public static final RendererState PRESENT = new RendererState("PRESENT", 2);

        private static final /* synthetic */ RendererState[] $values() {
            return new RendererState[]{NORMAL, CONTENT, PRESENT};
        }

        static {
            RendererState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private RendererState(String str, int i) {
        }

        public static EnumEntries<RendererState> getEntries() {
            return $ENTRIES;
        }

        public static RendererState valueOf(String str) {
            return (RendererState) Enum.valueOf(RendererState.class, str);
        }

        public static RendererState[] values() {
            return (RendererState[]) $VALUES.clone();
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class a implements cga {

        /* renamed from: a  reason: collision with root package name */
        public final View f13537a;

        public a(View view) {
            Intrinsics.checkNotNullParameter(view, "cover");
            this.f13537a = view;
        }

        @Override // com.oplus.aiunit.vision.upa
        public final View getView() {
            return this.f13537a;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class c implements k1e {

        /* renamed from: a  reason: collision with root package name */
        public final cga f13539a;
        public final ega b;

        public c(a aVar, b bVar) {
            Intrinsics.checkNotNullParameter(aVar, "oliveImage");
            Intrinsics.checkNotNullParameter(bVar, "oliveVideo");
            this.f13539a = aVar;
            this.b = bVar;
        }

        @Override // com.oplus.aiunit.vision.k1e
        public final ega a() {
            return this.b;
        }

        @Override // com.oplus.aiunit.vision.k1e
        public final cga b() {
            return this.f13539a;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class d {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13540a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[OliveState.values().length];
            try {
                iArr[OliveState.COVER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OliveState.COVER_TO_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OliveState.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OliveState.VIDEO_TO_COVER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f13540a = iArr;
            int[] iArr2 = new int[OLiveTransitionType.values().length];
            try {
                iArr2[OLiveTransitionType.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[OLiveTransitionType.DEFAULT_ANIMATION.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[OLiveTransitionType.FOV_ANIMATION.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
            int[] iArr3 = new int[OLiveStateRequest.values().length];
            try {
                iArr3[OLiveStateRequest.COVER_TO_VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr3[OLiveStateRequest.VIDEO_TO_COVER.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            c = iArr3;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function1<p9e, Unit> {
        public static final e INSTANCE = new e();

        public e() {
            super(1);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(p9e p9e) {
            invoke(p9e);
            return Unit.INSTANCE;
        }

        public final void invoke(p9e p9e) {
            Intrinsics.checkNotNullParameter(p9e, "it");
            p9e.onContentChanged();
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Boolean> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("is_support_olive_edr_rate", false, 4));
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<String> {
        final /* synthetic */ Long $targetPosition;
        final /* synthetic */ OLiveRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(OLiveRenderer oLiveRenderer, Long l) {
            super(0);
            this.this$0 = oLiveRenderer;
            this.$targetPosition = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[notifyUpdateOliveVideoDrawablePreparePosition] slot = " + this.this$0.l + ", targetPosition = " + this.$targetPosition;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<b> {
        final /* synthetic */ OLiveRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public h(OLiveRenderer oLiveRenderer) {
            super(0);
            this.this$0 = oLiveRenderer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final b invoke() {
            return new b(this.this$0);
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<String> {
        final /* synthetic */ OLiveRenderer this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public i(OLiveRenderer oLiveRenderer) {
            super(0);
            this.this$0 = oLiveRenderer;
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "<onPageBrightenEnableEvenInvisibleChanged> logIndex=" + this.this$0.l + " isHdrVideo=" + this.this$0.Q();
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function2<Integer, Integer, Unit> {
        final /* synthetic */ OLiveRenderer this$0;

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function0<String> {
            final /* synthetic */ int $h;
            final /* synthetic */ int $w;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2) {
                super(0);
                this.$w = i;
                this.$h = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<onVideoContentSizeChanged> video res size is invalid:w=");
                sb.append(this.$w);
                sb.append(" h=");
                return cic.a(sb, this.$h, " , do nothing.");
            }
        }

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ int $parentH;
            final /* synthetic */ int $parentW;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i, int i2) {
                super(0);
                this.$parentW = i;
                this.$parentH = i2;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("<onVideoContentSizeChanged> parentView size is invalid:parentW=");
                sb.append(this.$parentW);
                sb.append(" parentH=");
                return cic.a(sb, this.$parentH, " , do nothing.");
            }
        }

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            public static final c INSTANCE = new c();

            public c() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<onVideoContentSizeChanged> video res and parent view has same ratio, and size fit parent, no need to relayout.";
            }
        }

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class d extends Lambda implements Function0<String> {
            public static final d INSTANCE = new d();

            public d() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<onVideoContentSizeChanged> videoDisplayRect width or height is NaN, return!";
            }
        }

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class e extends Lambda implements Function0<String> {
            final /* synthetic */ int $h;
            final /* synthetic */ int $parentH;
            final /* synthetic */ int $parentW;
            final /* synthetic */ Size $targetSize;
            final /* synthetic */ int $w;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public e(int i, int i2, int i3, int i4, Size size) {
                super(0);
                this.$parentW = i;
                this.$parentH = i2;
                this.$w = i3;
                this.$h = i4;
                this.$targetSize = size;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "<onVideoContentSizeChanged> parentW=" + this.$parentW + " parentH=" + this.$parentH + " w=" + this.$w + " h=" + this.$h + ", relayout to targetSize=" + this.$targetSize + FilenameUtils.EXTENSION_SEPARATOR;
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public l(OLiveRenderer oLiveRenderer) {
            super(2);
            this.this$0 = oLiveRenderer;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
            invoke(num.intValue(), num2.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i, int i2) {
            RectF rectF;
            Drawable drawable;
            SizeF sizeF;
            View v = this.this$0.i.v();
            OLiveRenderer oLiveRenderer = this.this$0;
            View view = v;
            if (i <= 0 || i2 <= 0) {
                kg8.P("OLiveRenderer", null, new a(i, i2), 2);
                return;
            }
            ViewParent parent = view.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                int width = viewGroup.getWidth();
                int height = viewGroup.getHeight();
                if (width <= 0 || height <= 0) {
                    kg8.P("OLiveRenderer", null, new b(width, height), 2);
                    return;
                }
                float f = ((float) i) / ((float) i2);
                if (!(f == ((float) width) / ((float) height)) || view.getWidth() != width) {
                    Size size = new Size(width, height);
                    yod yod = oLiveRenderer.q;
                    RectF p = yod != null ? yod.p() : null;
                    yod yod2 = oLiveRenderer.q;
                    RectF j = yod2 != null ? yod2.j() : null;
                    if (p != null && !p.isEmpty()) {
                        if (j != null && j.isEmpty()) {
                            if (Float.isNaN(p.width()) || Float.isNaN(p.height()) || Float.isNaN(j.width()) || Float.isNaN(j.height())) {
                                rectF = new RectF(new Rect(0, 0, size.getWidth(), size.getHeight()));
                            } else {
                                yod yod3 = oLiveRenderer.q;
                                if (yod3 == null || (drawable = yod3.f12644a) == null) {
                                    rectF = new RectF(new Rect(0, 0, size.getWidth(), size.getHeight()));
                                } else if (drawable.getIntrinsicWidth() <= 0 || drawable.getIntrinsicHeight() <= 0) {
                                    rectF = new RectF(new Rect(0, 0, size.getWidth(), size.getHeight()));
                                } else {
                                    RectF rectF2 = new RectF(p);
                                    Intrinsics.checkNotNullParameter(p, "<this>");
                                    float width2 = p.width() / p.height();
                                    if (Float.isNaN(f)) {
                                        rectF = new RectF(new Rect(0, 0, size.getWidth(), size.getHeight()));
                                    } else {
                                        if (!(width2 == f)) {
                                            Intrinsics.checkNotNullParameter(p, "<this>");
                                            float width3 = p.width();
                                            float height2 = p.height();
                                            SizeF sizeF2 = new SizeF(width3, height2);
                                            Intrinsics.checkNotNullParameter(sizeF2, "<this>");
                                            if (f == 0.0f) {
                                                kg8.P("SizeExt", null, new ysk(f), 2);
                                                sizeF = new SizeF(0.0f, 0.0f);
                                            } else if (sizeF2.getHeight() <= 0.0f || sizeF2.getWidth() <= 0.0f) {
                                                kg8.P("SizeExt", null, new zsk(sizeF2), 2);
                                                sizeF = sizeF2;
                                            } else {
                                                float width4 = sizeF2.getWidth();
                                                float height3 = sizeF2.getHeight();
                                                if (f < sizeF2.getWidth() / sizeF2.getHeight()) {
                                                    height3 = width4 / f;
                                                } else {
                                                    width4 = height3 * f;
                                                }
                                                sizeF = new SizeF(width4, height3);
                                            }
                                            float width5 = sizeF.getWidth();
                                            float height4 = sizeF.getHeight();
                                            float f2 = ((width3 - width5) * 0.5f) + p.left;
                                            float f3 = ((height2 - height4) * 0.5f) + p.top;
                                            rectF2.set(new RectF(f2, f3, width5 + f2, height4 + f3));
                                        }
                                        float width6 = ((float) size.getWidth()) / ((float) drawable.getIntrinsicWidth());
                                        float height5 = ((float) size.getHeight()) / ((float) drawable.getIntrinsicHeight());
                                        rectF = new RectF(rectF2.left * width6, rectF2.top * height5, rectF2.right * width6, rectF2.bottom * height5);
                                    }
                                }
                            }
                            if (!Float.isNaN(rectF.width()) || Float.isNaN(rectF.height())) {
                                kg8.H("OLiveRenderer", 5, d.INSTANCE);
                                return;
                            }
                            Size g = xsk.g(xsk.a(new SizeF(rectF.width(), rectF.height()), f));
                            kg8.c("OLiveRenderer", 3, new e(width, height, i, i2, g));
                            zv5<View, Drawable> zv5 = oLiveRenderer.i;
                            ViewGroup.LayoutParams layoutParams = zv5.v().getLayoutParams();
                            if (layoutParams != null) {
                                Intrinsics.checkNotNull(layoutParams);
                                if (!(layoutParams.width == g.getWidth() && layoutParams.height == g.getHeight())) {
                                    layoutParams.width = g.getWidth();
                                    layoutParams.height = g.getHeight();
                                    FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
                                    if (layoutParams2 != null) {
                                        layoutParams2.gravity = 48;
                                    }
                                    zv5.v().setLayoutParams(layoutParams);
                                }
                            }
                            zln.p(zv5.v(), (int) rectF.left, (int) rectF.top, 0, 0, 12);
                            return;
                        }
                    }
                    rectF = new RectF(new Rect(0, 0, size.getWidth(), size.getHeight()));
                    if (!Float.isNaN(rectF.width())) {
                    }
                    kg8.H("OLiveRenderer", 5, d.INSTANCE);
                    return;
                }
                kg8.i("OLiveRenderer", c.INSTANCE, 2);
            }
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $coverCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public m(Ref.BooleanRef booleanRef) {
            super(1);
            this.$coverCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$coverCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class n extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $videoCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public n(Ref.BooleanRef booleanRef) {
            super(1);
            this.$videoCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$videoCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class o extends OliveView.AnimationStrategy {
        @Override // com.oplus.gallery.olivesdk.view.OliveView.AnimationStrategy
        public final void onImageAlphaChanged(float f, View view) {
            if (view instanceof SkImageView) {
                Drawable content = ((SkImageView) view).getContent();
                if (content != null) {
                    content.setAlpha((int) (f * ((float) 255)));
                    content.invalidateSelf();
                    return;
                }
                return;
            }
            super.onImageAlphaChanged(f, view);
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class p extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $coverCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public p(Ref.BooleanRef booleanRef) {
            super(1);
            this.$coverCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$coverCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class q extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $videoCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public q(Ref.BooleanRef booleanRef) {
            super(1);
            this.$videoCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$videoCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class r implements xae {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ OLiveRenderer f13541a;

        /* compiled from: OLiveRenderer.kt */
        /* loaded from: classes8.dex */
        public static final class a extends Lambda implements Function1<xae, Unit> {
            final /* synthetic */ boolean $isValid;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z) {
                super(1);
                this.$isValid = z;
            }

            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(xae xae) {
                invoke(xae);
                return Unit.INSTANCE;
            }

            public final void invoke(xae xae) {
                Intrinsics.checkNotNullParameter(xae, "it");
                xae.a(this.$isValid);
            }
        }

        public r(OLiveRenderer oLiveRenderer) {
            this.f13541a = oLiveRenderer;
        }

        @Override // com.oplus.aiunit.vision.xae
        public final void a(boolean z) {
            this.f13541a.B(new a(z));
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class s extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Function1<Boolean, Unit> $callback;
        final /* synthetic */ OLiveRenderer this$0;

        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public s(OLiveRenderer oLiveRenderer, Function1<? super Boolean, Unit> function1) {
            super(1);
            this.this$0 = oLiveRenderer;
            this.$callback = function1;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                this.this$0.U(RendererState.PRESENT);
                this.$callback.invoke(Boolean.TRUE);
                return;
            }
            this.$callback.invoke(Boolean.FALSE);
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class t extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $coverCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public t(Ref.BooleanRef booleanRef) {
            super(1);
            this.$coverCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$coverCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class u extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ Ref.BooleanRef $videoCallbackIsSuccess;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public u(Ref.BooleanRef booleanRef) {
            super(1);
            this.$videoCallbackIsSuccess = booleanRef;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            this.$videoCallbackIsSuccess.element = z;
        }
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class v extends Lambda implements Function0<String> {
        public static final v INSTANCE = new v();

        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[updateBrightenConfigWhenCoverToVideo] ignore for current state is video.";
        }
    }

    public OLiveRenderer(Context context, zv5<View, Drawable> zv5, zv5<View, Drawable> zv52) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(zv5, "coverRenderer");
        Intrinsics.checkNotNullParameter(zv52, "videoRenderer");
        this.g = context;
        this.h = zv5;
        this.i = zv52;
        this.j = new cd2(zv5);
        this.k = OLiveRenderer.class.getSimpleName() + zv5.getClass().getSimpleName() + zv52.getClass().getSimpleName() + Q();
        OliveView oliveView = new OliveView(context);
        oliveView.e(new c(new a(zv5.v()), new b(zv52.v())));
        zv52.v().setVisibility(4);
        oliveView.setAnimationStrategy(new o());
        this.p = oliveView;
        this.r = zv5.C();
        tpd tpd = new p9e() { // from class: com.oplus.aiunit.vision.tpd
            @Override // com.oplus.aiunit.vision.p9e
            public final void onContentChanged() {
                OLiveRenderer oLiveRenderer = OLiveRenderer.this;
                Intrinsics.checkNotNullParameter(oLiveRenderer, "this$0");
                oLiveRenderer.A(OLiveRenderer.e.INSTANCE);
            }
        };
        r rVar = new r(this);
        OliveState oliveState = OliveState.COVER;
        this.t = oliveState;
        this.u = oliveState;
        zv5.z(rVar);
        zv5.y(tpd);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function0<String> C() {
        return this.r;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final String D() {
        return this.k;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function3<Integer, View, tx0, Unit> E() {
        return new Function3<Integer, View, tx0, Unit>(this) { // from class: com.oplus.gallery.business.renderer.olive.OLiveRenderer.j
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, View view, tx0 tx0) {
                invoke(num.intValue(), view, tx0);
                return Unit.INSTANCE;
            }

            public final void invoke(int i2, View view, tx0 tx0) {
                Intrinsics.checkNotNullParameter(view, "p1");
                Intrinsics.checkNotNullParameter(tx0, "p2");
                OLiveRenderer oLiveRenderer = (OLiveRenderer) this.receiver;
                Function3<Integer, View, tx0, Unit> E = oLiveRenderer.h.E();
                if (E != null) {
                    E.invoke(Integer.valueOf(i2), view, tx0);
                }
                Function3<Integer, View, tx0, Unit> E2 = oLiveRenderer.i.E();
                if (E2 != null) {
                    E2.invoke(Integer.valueOf(i2), view, tx0);
                }
            }
        };
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final Function2<RectF, Rect, Unit> F() {
        return new Function2<RectF, Rect, Unit>(this) { // from class: com.oplus.gallery.business.renderer.olive.OLiveRenderer.k
            /* Return type fixed from 'java.lang.Object' to match base method */
            /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(RectF rectF, Rect rect) {
                invoke(rectF, rect);
                return Unit.INSTANCE;
            }

            public final void invoke(RectF rectF, Rect rect) {
                Intrinsics.checkNotNullParameter(rectF, "p0");
                Intrinsics.checkNotNullParameter(rect, "p1");
                OLiveRenderer oLiveRenderer = (OLiveRenderer) this.receiver;
                Function2<RectF, Rect, Unit> F = oLiveRenderer.h.F();
                if (F != null) {
                    F.invoke(rectF, rect);
                }
                Function2<RectF, Rect, Unit> F2 = oLiveRenderer.i.F();
                if (F2 != null) {
                    F2.invoke(rectF, rect);
                }
            }
        };
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void G(boolean z) {
        T(Boolean.valueOf(z));
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void H(Function1<? super Boolean, Unit> function1) {
        GalleryApplication galleryApplication;
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        OliveView oliveView = this.p;
        oliveView.getClass();
        upd upd = this.v;
        Intrinsics.checkNotNullParameter(upd, "stateChangeCallback");
        hbo hbo = oliveView.b;
        hbo.getClass();
        Intrinsics.checkNotNullParameter(upd, "stateChangeCallback");
        hbo.f3639a.add(upd);
        Context applicationContext = this.g.getApplicationContext();
        AutoCloseable autoCloseable = null;
        if (applicationContext instanceof GalleryApplication) {
            galleryApplication = (GalleryApplication) applicationContext;
        } else {
            galleryApplication = null;
        }
        if (galleryApplication != null) {
            autoCloseable = galleryApplication.a(pba.class);
        }
        this.x = (pba) autoCloseable;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.h.H(new m(booleanRef));
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        this.i.H(new n(booleanRef2));
        if (!booleanRef.element || !booleanRef2.element) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        U(RendererState.CONTENT);
        function1.invoke(Boolean.TRUE);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void I(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        V(null);
        OliveView oliveView = this.p;
        oliveView.getClass();
        upd upd = this.v;
        Intrinsics.checkNotNullParameter(upd, "stateChangeCallback");
        hbo hbo = oliveView.b;
        hbo.getClass();
        Intrinsics.checkNotNullParameter(upd, "stateChangeCallback");
        hbo.f3639a.remove(upd);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.h.I(new p(booleanRef));
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        this.i.I(new q(booleanRef2));
        if (!booleanRef.element || !booleanRef2.element) {
            function1.invoke(Boolean.FALSE);
        } else {
            U(RendererState.NORMAL);
            function1.invoke(Boolean.TRUE);
        }
        pba pba = this.x;
        if (pba != null) {
            pba.close();
        }
        this.x = null;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void K(Function0<String> function0) {
        Intrinsics.checkNotNullParameter(function0, "<set-?>");
        this.r = function0;
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void L(Function2<? super Integer, ? super Integer, Unit> function2) {
        Intrinsics.checkNotNullParameter(function2, "value");
        this.h.L(function2);
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void M(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        T(Boolean.TRUE);
        this.h.M(new s(this, function1));
    }

    @Override // com.oplus.aiunit.vision.zv5
    public final void N(Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        this.h.N(new t(booleanRef));
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        this.i.N(new u(booleanRef2));
        if (!booleanRef.element || !booleanRef2.element) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        U(RendererState.CONTENT);
        function1.invoke(Boolean.TRUE);
    }

    public final OLiveState O() {
        int i2 = d.f13540a[this.u.ordinal()];
        if (i2 == 1 || i2 == 2) {
            return OLiveState.COVER;
        }
        if (i2 == 3 || i2 == 4) {
            return OLiveState.VIDEO;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final b P() {
        return (b) this.s.getValue();
    }

    public final boolean Q() {
        hf2 hf2;
        zv5<View, Drawable> zv5 = this.i;
        if (zv5 instanceof hf2) {
            hf2 = (hf2) zv5;
        } else {
            hf2 = null;
        }
        if (hf2 == null || !hf2.l) {
            return false;
        }
        return true;
    }

    public final void R(oj ojVar) {
        AVPlayer.d dVar;
        Long l2;
        boolean z;
        LongRange longRange;
        yod yod = this.q;
        Long l3 = null;
        if (yod != null) {
            dVar = yod.c();
        } else {
            dVar = null;
        }
        boolean z2 = false;
        if (dVar != null) {
            l2 = 0L;
        } else {
            Boolean bool = this.m;
            if (bool != null) {
                z = bool.booleanValue();
            } else {
                z = false;
            }
            if (!z) {
                LongRange b2 = P().b().b();
                if (b2 != null) {
                    l2 = b2.getStart();
                }
                l2 = null;
            } else if (!this.z || !P().d()) {
                if (!(((LongRange) P().b.getValue()) == null || (longRange = (LongRange) P().b.getValue()) == null)) {
                    l2 = longRange.getStart();
                }
                l2 = null;
            } else {
                LongRange b3 = P().b().b();
                if (b3 != null) {
                    l2 = b3.getStart();
                }
                l2 = null;
            }
        }
        kg8.i("OLiveRenderer", new g(this, l2), 2);
        if (l2 != null) {
            if (l2.longValue() > 0) {
                z2 = true;
            }
            if (z2) {
                l3 = l2;
            }
        }
        ojVar.f = l3;
        kg8.i("AVPlayerDrawable", new pj(l2), 2);
    }

    /* renamed from: S */
    public final void t(yod yod) {
        Drawable drawable;
        mcn mcn;
        Drawable drawable2;
        k8a k8a;
        Drawable drawable3;
        if (!Intrinsics.areEqual(yod, this.q)) {
            if (!(yod == null || (drawable3 = yod.f12644a) == null)) {
                this.h.t(drawable3);
            }
            oj ojVar = null;
            if (yod != null) {
                drawable = yod.b;
            } else {
                drawable = null;
            }
            if (drawable instanceof mcn) {
                mcn = (mcn) drawable;
            } else {
                mcn = null;
            }
            if (mcn != null) {
                zv5<View, Drawable> zv5 = this.i;
                if (zv5 instanceof k8a) {
                    k8a = (k8a) zv5;
                } else {
                    k8a = null;
                }
                if (k8a != null) {
                    k8a.r(Boolean.FALSE);
                }
                zv5.L(this.w);
                zv5.t(mcn);
            }
            this.q = yod;
            if (yod != null) {
                drawable2 = yod.b;
            } else {
                drawable2 = null;
            }
            if (drawable2 instanceof oj) {
                ojVar = (oj) drawable2;
            }
            if (ojVar != null) {
                R(ojVar);
            }
            b P = P();
            b.a a2 = P.a();
            AVController a3 = P.b().a();
            a2.getClass();
            Intrinsics.checkNotNullParameter(a3, "controller");
            if (!Intrinsics.areEqual(a3, a2.f13543a)) {
                a2.c.e = AVController.PlaybackState.IDLE;
                AVController aVController = a2.f13543a;
                b.c cVar = a2.b;
                aVController.i(cVar);
                a2.f13543a.pause();
                AVController.b.a(a3, cVar, 6);
                a2.f13543a = a3;
            }
            V(yod);
        }
    }

    public final void T(Boolean bool) {
        Drawable drawable;
        if (bool != null && !Intrinsics.areEqual(bool, this.m)) {
            this.m = bool;
            boolean booleanValue = bool.booleanValue();
            kg8.i("OLiveRenderer", new wpd(this, booleanValue), 2);
            yod yod = this.q;
            oj ojVar = null;
            if (yod != null) {
                drawable = yod.b;
            } else {
                drawable = null;
            }
            if (drawable instanceof oj) {
                ojVar = (oj) drawable;
            }
            if (ojVar != null) {
                R(ojVar);
            }
            if (booleanValue) {
                W(true);
            }
        }
    }

    public final void U(RendererState rendererState) {
        if (this.n != rendererState) {
            this.n = rendererState;
            b P = P();
            P.getClass();
            Intrinsics.checkNotNullParameter(rendererState, "rendererState");
            b.f c2 = P.c();
            kg8.i("OLiveStateOperator", new j(rendererState, P), 2);
            if (P.d() && c2 == b.f.RENDERER && !P.b().d()) {
                P.f13542a = null;
                P.a().f13543a.pause();
                if (P.b().e() == null) {
                    LongRange b2 = P.b().b();
                    if (b2 != null) {
                        P.a().a(b2.getStart().longValue());
                        return;
                    }
                    return;
                }
                P.a().a(0);
            } else if (c2 == b.f.NORMAL) {
                b.a a2 = P.a();
                a2.getClass();
                a2.c.e = AVController.PlaybackState.IDLE;
                a2.f13543a.i(a2.b);
                a2.f13543a.pause();
            }
        }
    }

    public final void V(yod yod) {
        View view;
        boolean z;
        zv5<View, Drawable> zv5 = this.i;
        ViewParent parent = zv5.v().getParent();
        RectF rectF = null;
        if (parent instanceof View) {
            view = (View) parent;
        } else {
            view = null;
        }
        if (view != null) {
            if (yod == null) {
                view.setBackground(null);
                zv5.v().setForeground(null);
                return;
            }
            zea zea = yod.c;
            Bitmap i2 = zea.i();
            boolean z2 = true;
            if (i2 == null || i2.isRecycled()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                RectF p2 = zea.p();
                View v2 = zv5.v();
                vc3 vc3 = new vc3(i2);
                if (p2 != null) {
                    float f2 = (float) 4;
                    p2.left = RangesKt.coerceAtLeast(p2.left - f2, 0.0f);
                    p2.top = RangesKt.coerceAtLeast(p2.top - f2, 0.0f);
                    p2.right = RangesKt.coerceAtMost(p2.right + f2, (float) getWidth());
                    p2.bottom = RangesKt.coerceAtMost(p2.bottom + f2, (float) getHeight());
                    rectF = p2;
                }
                vc3.m = rectF;
                v2.setForeground(vc3);
            }
            Bitmap h2 = zea.h();
            if (h2 == null || h2.isRecycled()) {
                z2 = false;
            }
            if (z2) {
                view.setBackground(new BitmapDrawable(view.getResources(), h2));
            }
        }
    }

    public final void W(boolean z) {
        boolean z2;
        ega video;
        View view;
        SurfaceControl b2;
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        pba pba2;
        com.oplus.gallery.framework.abilities.hardware.f v52;
        OliveState oliveState;
        if (z || !((oliveState = this.u) == OliveState.VIDEO || oliveState == OliveState.COVER_TO_VIDEO)) {
            boolean booleanValue = ((Boolean) this.y.getValue()).booleanValue();
            boolean z3 = true;
            OliveView oliveView = this.p;
            if (!booleanValue || !dnn.a(oliveView)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 && !Q() && (pba2 = this.x) != null && (v52 = pba2.v5()) != null) {
                v52.c(IScreen.EdrScene.IMAGE_EDR_EXIT, ErrorCode.REASON_TEE, 500);
            }
            if (this.j.f2731a == null) {
                z3 = false;
            }
            if (z3 && (video = oliveView.getVideo()) != null && (view = video.getView()) != null && (b2 = wx6.b(view)) != null) {
                Lazy lazy = gbn.f4514a;
                if (gbn.e() && (pba = this.x) != null && (v5 = pba.v5()) != null) {
                    v5.m(b2, IBrightenSession.SessionEvent.FORCE_RENDERING_BY_GPU);
                    return;
                }
                return;
            }
            return;
        }
        kg8.c("OLiveRenderer", 5, v.INSTANCE);
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final void a() {
        this.h.J();
        this.i.J();
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void b() {
        this.j.b();
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void c(boolean z) {
        this.j.c(z);
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void e() {
        vja vja;
        zv5<View, Drawable> zv5 = this.h;
        vja vja2 = null;
        if (zv5 instanceof vja) {
            vja = (vja) zv5;
        } else {
            vja = null;
        }
        if (vja != null) {
            vja.e();
        }
        zv5<View, Drawable> zv52 = this.i;
        if (zv52 instanceof vja) {
            vja2 = (vja) zv52;
        }
        if (vja2 != null) {
            vja2.e();
        }
    }

    @Override // com.oplus.aiunit.vision.rha
    public final void f() {
        AVPlayer.d dVar;
        pba pba;
        com.oplus.gallery.framework.abilities.hardware.f v5;
        yod yod = this.q;
        if (yod != null) {
            dVar = yod.c();
        } else {
            dVar = null;
        }
        if (dVar == null && (pba = this.x) != null && (v5 = pba.v5()) != null) {
            v5.c(IScreen.EdrScene.IMAGE_EDR_ENTER, 400, 500);
        }
    }

    @Override // com.oplus.aiunit.vision.pha
    public final void g(boolean z) {
        pha pha;
        if (bi8.I() == 1) {
            kg8.c("OLiveRenderer", 3, new i(this));
        }
        if (Q()) {
            zv5<View, Drawable> zv5 = this.h;
            if (zv5 instanceof pha) {
                pha = (pha) zv5;
            } else {
                pha = null;
            }
            if (pha != null) {
                pha.g(z);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getHeight() {
        return this.h.getHeight();
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final int getWidth() {
        return this.h.getWidth();
    }

    @Override // com.oplus.aiunit.vision.oha
    public final void h(Rect rect) {
        this.j.h(rect);
    }

    @Override // com.oplus.aiunit.vision.sha
    public final void i(int i2) {
        zv5<View, Drawable> zv5 = this.i;
        if (zv5.v().getVisibility() != i2) {
            zv5.v().setVisibility(i2);
        }
    }

    @Override // com.oplus.aiunit.vision.yba
    public final void j(String str) {
        yba yba;
        Intrinsics.checkNotNullParameter(str, "reason");
        zv5<View, Drawable> zv5 = this.i;
        if (zv5 instanceof yba) {
            yba = (yba) zv5;
        } else {
            yba = null;
        }
        if (yba != null) {
            yba.j(str);
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object k() {
        return this.q;
    }

    @Override // com.oplus.aiunit.vision.rha
    public final void l() {
        b P = P();
        if (P.b().d() && P.d() && P.c() == b.f.RENDERER) {
            P.f(true);
        }
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void m() {
        vja vja;
        zv5<View, Drawable> zv5 = this.i;
        if (zv5 instanceof vja) {
            vja = (vja) zv5;
        } else {
            vja = null;
        }
        if (vja != null) {
            vja.m();
        }
    }

    @Override // com.oplus.aiunit.vision.oia
    public final void n(boolean z) {
        this.z = z;
    }

    @Override // com.oplus.aiunit.vision.pha
    @MainThread
    public final void o(boolean z, boolean z2) {
        this.j.o(z, z2);
    }

    @Override // com.oplus.aiunit.vision.tha
    public final void onPageScrollStateChanged(int i2) {
        tha tha;
        zv5<View, Drawable> zv5 = this.h;
        tha tha2 = null;
        if (zv5 instanceof tha) {
            tha = (tha) zv5;
        } else {
            tha = null;
        }
        if (tha != null) {
            tha.onPageScrollStateChanged(i2);
        }
        zv5<View, Drawable> zv52 = this.i;
        if (zv52 instanceof tha) {
            tha2 = (tha) zv52;
        }
        if (tha2 != null) {
            tha2.onPageScrollStateChanged(i2);
        }
    }

    @Override // com.oplus.gallery.framework.abilities.hardware.screen.hdr.a
    public final void p(IBrightenSession.ChannelState channelState) {
        Intrinsics.checkNotNullParameter(channelState, "state");
        this.j.p(channelState);
    }

    @Override // com.oplus.aiunit.vision.qda
    public final void s(String str) {
        Intrinsics.checkNotNullParameter(str, "reason");
        this.j.s(str);
    }

    @Override // com.oplus.aiunit.vision.vja
    public final void u(boolean z) {
        vja vja;
        zv5<View, Drawable> zv5 = this.h;
        vja vja2 = null;
        if (zv5 instanceof vja) {
            vja = (vja) zv5;
        } else {
            vja = null;
        }
        if (vja != null) {
            vja.u(z);
        }
        zv5<View, Drawable> zv52 = this.i;
        if (zv52 instanceof vja) {
            vja2 = (vja) zv52;
        }
        if (vja2 != null) {
            vja2.u(z);
        }
    }

    @Override // com.oplus.aiunit.vision.p7a
    public final Object v() {
        return this.p;
    }

    @Override // com.oplus.aiunit.vision.pha
    @MainThread
    public final void x(boolean z) {
        this.j.x(z);
    }

    /* compiled from: OLiveRenderer.kt */
    /* loaded from: classes8.dex */
    public static final class b implements ega {

        /* renamed from: a  reason: collision with root package name */
        public final View f13538a;

        public b(View view) {
            Intrinsics.checkNotNullParameter(view, "video");
            this.f13538a = view;
        }

        @Override // com.oplus.aiunit.vision.ega
        public final boolean b() {
            return true;
        }

        @Override // com.oplus.aiunit.vision.upa
        public final View getView() {
            return this.f13538a;
        }

        @Override // com.oplus.aiunit.vision.ega
        public final void setPlayer(mpd mpd) {
        }
    }
}
