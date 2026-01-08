package com.oplus.gallery.photo_page.widget.seekbar;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Size;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Interpolator;
import androidx.annotation.MainThread;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.app.NotificationCompat;
import androidx.dynamicanimation.animation.FloatValueHolder;
import androidx.exifinterface.media.ExifInterface;
import com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.oplus.aiunit.vision.b6m;
import com.oplus.aiunit.vision.bi8;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.l6m;
import com.oplus.aiunit.vision.qi8;
import com.oplus.aiunit.vision.w42;
import com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader;
import com.oplus.gallery.photo_page.widget.seekbar.a;
import com.oplus.gallery.photo_page.widget.seekbar.c;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.Job;

/* compiled from: ThumbnailSeekBar.kt */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0001\fJ\b\u0010\u0004\u001a\u00020\u0003H\u0016J\b\u0010\u0005\u001a\u00020\u0003H\u0016J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0017J\b\u0010\t\u001a\u00020\u0003H\u0016J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0003H\u0017R*\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8\u0006@GX\u000e¢\u0006\u0012\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R*\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R*\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R*\u0010 \u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u0013\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R*\u0010$\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0013\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R*\u0010(\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b%\u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R.\u00100\u001a\u0004\u0018\u00010)2\b\u0010\u0006\u001a\u0004\u0018\u00010)8\u0006@GX\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00102\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u000b8\u0006@GX\u000e¢\u0006\u0012\n\u0004\b1\u0010\r\u001a\u0004\b2\u0010\u000f\"\u0004\b3\u0010\u0011R\u001b\u00109\u001a\u0002048BX\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R*\u0010=\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b:\u0010\u0013\u001a\u0004\b;\u0010\u0015\"\u0004\b<\u0010\u0017R*\u0010A\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00038\u0006@GX\u000e¢\u0006\u0012\n\u0004\b>\u0010\u0013\u001a\u0004\b?\u0010\u0015\"\u0004\b@\u0010\u0017R*\u0010I\u001a\u00020B2\u0006\u0010\u0006\u001a\u00020B8\u0006@GX\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010K\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bJ\u0010\r\u001a\u0004\bK\u0010\u000f\"\u0004\bL\u0010\u0011R\"\u0010N\u001a\u00020\u000b8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\bM\u0010\r\u001a\u0004\bN\u0010\u000f\"\u0004\bO\u0010\u0011R$\u0010W\u001a\u0004\u0018\u00010P8\u0016@\u0016X\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010T\"\u0004\bU\u0010VR\u001b\u0010\\\u001a\u00020X8BX\u0002¢\u0006\f\n\u0004\bY\u00106\u001a\u0004\bZ\u0010[R\u001b\u0010a\u001a\u00020]8BX\u0002¢\u0006\f\n\u0004\b^\u00106\u001a\u0004\b_\u0010`R\u001b\u0010f\u001a\u00020b8BX\u0002¢\u0006\f\n\u0004\bc\u00106\u001a\u0004\bd\u0010eR\u001b\u0010i\u001a\u00020]8BX\u0002¢\u0006\f\n\u0004\bg\u00106\u001a\u0004\bh\u0010`R\u001b\u0010l\u001a\u00020b8BX\u0002¢\u0006\f\n\u0004\bj\u00106\u001a\u0004\bk\u0010eR\u001b\u0010q\u001a\u00020m8BX\u0002¢\u0006\f\n\u0004\bn\u00106\u001a\u0004\bo\u0010pR\u001b\u0010t\u001a\u00020b8BX\u0002¢\u0006\f\n\u0004\br\u00106\u001a\u0004\bs\u0010eR\u001b\u0010y\u001a\u00020u8BX\u0002¢\u0006\f\n\u0004\bv\u00106\u001a\u0004\bw\u0010xR(\u0010\u001a\u0004\u0018\u00010z2\b\u0010\u0006\u001a\u0004\u0018\u00010z8F@GX\u000e¢\u0006\f\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R+\u0010\u0001\u001a\u00030\u00012\u0007\u0010\u0006\u001a\u00030\u00018F@GX\u000e¢\u0006\u0010\u001a\u0006\b\u0001\u0010\u0001\"\u0006\b\u0001\u0010\u0001R\u0018\u0010\u0001\u001a\u0004\u0018\u00010)8BX\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010-R\u0016\u0010\u0001\u001a\u00020\u00038BX\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0015R\u0016\u0010\u0001\u001a\u00020\u00038BX\u0004¢\u0006\u0007\u001a\u0005\b\u0001\u0010\u0015¨\u0006\u0001"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar;", "Landroid/view/View;", "Lcom/oplus/gallery/photo_page/widget/seekbar/a;", "", "getProgress", "getMin", "value", "", "setMin", "getMax", "setMax", "", com.baidu.mapauto.auth.net.a.b, "Z", "isSeamlessAnimationEnabled", "()Z", "setSeamlessAnimationEnabled", "(Z)V", "b", "I", "getSliceGap", "()I", "setSliceGap", "(I)V", "sliceGap", "c", "getSliceMaxCount", "setSliceMaxCount", "sliceMaxCount", "d", "getSliceWidth", "setSliceWidth", "sliceWidth", "e", "getSliceHeight", "setSliceHeight", "sliceHeight", "f", "getThumbResourceId", "setThumbResourceId", "thumbResourceId", "Landroid/graphics/Bitmap;", "g", "Landroid/graphics/Bitmap;", "getThumbContent", "()Landroid/graphics/Bitmap;", "setThumbContent", "(Landroid/graphics/Bitmap;)V", "thumbContent", "h", "isThumbVisible", "setThumbVisible", "Lcom/coui/appcompat/animation/dynamicanimation/COUIDynamicAnimation$OnAnimationEndListener;", "i", "Lkotlin/Lazy;", "getOnThumbAnimationEndListener", "()Lcom/coui/appcompat/animation/dynamicanimation/COUIDynamicAnimation$OnAnimationEndListener;", "onThumbAnimationEndListener", "k", "getThumbTopOffset", "setThumbTopOffset", "thumbTopOffset", "l", "getThumbBottomOffset", "setThumbBottomOffset", "thumbBottomOffset", "Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$MeasureMode;", "m", "Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$MeasureMode;", "getMeasureMode", "()Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$MeasureMode;", "setMeasureMode", "(Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$MeasureMode;)V", "measureMode", "n", "isUserInputEnabled", "setUserInputEnabled", "o", "isSeekable", "setSeekable", "Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", "p", "Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", "getOnSeekBarChangeListener", "()Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;", "setOnSeekBarChangeListener", "(Lcom/oplus/gallery/photo_page/widget/seekbar/a$a;)V", "onSeekBarChangeListener", "Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader$e;", "q", "getOnBitmapLoadedListener", "()Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader$e;", "onBitmapLoadedListener", "Landroid/graphics/Paint;", "r", "getProgressPaint", "()Landroid/graphics/Paint;", "progressPaint", "Lcom/coui/appcompat/animation/dynamicanimation/COUISpringAnimation;", "t", "getProgressAnimation", "()Lcom/coui/appcompat/animation/dynamicanimation/COUISpringAnimation;", "progressAnimation", "u", "getExpiredProgressPaint", "expiredProgressPaint", "w", "getExpiredProgressAnimation", "expiredProgressAnimation", "Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader;", "x", "getThumbnailSeekBarLoader", "()Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBarLoader;", "thumbnailSeekBarLoader", "R", "getThumbAnimation", "thumbAnimation", "", ExifInterface.LONGITUDE_WEST, "getItemDrawableRadius", "()F", "itemDrawableRadius", "Lcom/oplus/gallery/photo_page/widget/seekbar/c;", "getSliceRetrieverFactory", "()Lcom/oplus/gallery/photo_page/widget/seekbar/c;", "setSliceRetrieverFactory", "(Lcom/oplus/gallery/photo_page/widget/seekbar/c;)V", "sliceRetrieverFactory", "Landroid/view/animation/Interpolator;", "getSliceRetrieverInterpolator", "()Landroid/view/animation/Interpolator;", "setSliceRetrieverInterpolator", "(Landroid/view/animation/Interpolator;)V", "sliceRetrieverInterpolator", "getDrawingThumbBitmap", "drawingThumbBitmap", "getContentWidth", "contentWidth", "getContentHeight", "contentHeight", "MeasureMode", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nThumbnailSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailSeekBar.kt\ncom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1282:1\n1#2:1283\n*E\n"})
/* loaded from: classes8.dex */
public class ThumbnailSeekBar extends View implements a {
    public static final /* synthetic */ int k0 = 0;
    public final Rect A;
    public final Rect B;
    public Bitmap C;
    public Bitmap D;
    public final Path E;
    public final Path F;
    public final Rect G;
    public final Rect H;
    public Bitmap O;
    public final Paint P;
    public final FloatValueHolder Q;
    public final Lazy R;
    public int S;
    public int T;
    public int U;
    public final Rect V;
    public final Lazy W;

    /* renamed from: a  reason: collision with root package name */
    public boolean f14667a;
    public int a0;
    public int b;
    public int b0;
    public int c;
    public boolean c0;
    public int d;
    public boolean d0;
    public int e;
    public boolean e0;
    public int f;
    public boolean f0;
    public Bitmap g;
    public int g0;
    public boolean h;
    public int h0;
    public final Lazy i;
    public int i0;
    public COUIDynamicAnimation.OnAnimationEndListener j;
    public int j0;
    public int k;
    public int l;
    public MeasureMode m;
    public boolean n;
    public boolean o;
    public a.AbstractC0903a p;
    public final Lazy q;
    public final Lazy r;
    public final FloatValueHolder s;
    public final Lazy t;
    public final Lazy u;
    public final FloatValueHolder v;
    public final Lazy w;
    public final Lazy x;
    public final Rect y;
    public final Rect z;

    /* compiled from: ThumbnailSeekBar.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$MeasureMode;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", com.baidu.mapauto.auth.net.a.b, "VIEW_SIZE", "SLICE_SIZE", "photo_page_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes8.dex */
    public static final class MeasureMode extends Enum<MeasureMode> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ MeasureMode[] $VALUES;
        public static final MeasureMode VIEW_SIZE = new MeasureMode("VIEW_SIZE", 0);
        public static final MeasureMode SLICE_SIZE = new MeasureMode("SLICE_SIZE", 1);
        public static final a Companion = new a();

        /* compiled from: ThumbnailSeekBar.kt */
        /* loaded from: classes8.dex */
        public static final class a {
        }

        private static final /* synthetic */ MeasureMode[] $values() {
            return new MeasureMode[]{VIEW_SIZE, SLICE_SIZE};
        }

        static {
            MeasureMode[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private MeasureMode(String str, int i) {
        }

        public static EnumEntries<MeasureMode> getEntries() {
            return $ENTRIES;
        }

        public static MeasureMode valueOf(String str) {
            return (MeasureMode) Enum.valueOf(MeasureMode.class, str);
        }

        public static MeasureMode[] values() {
            return (MeasureMode[]) $VALUES.clone();
        }
    }

    /* compiled from: ThumbnailSeekBar.kt */
    @SourceDebugExtension({"SMAP\nThumbnailSeekBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ThumbnailSeekBar.kt\ncom/oplus/gallery/photo_page/widget/seekbar/ThumbnailSeekBar$OnBitmapDataLoadedListenerImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1282:1\n1#2:1283\n*E\n"})
    /* loaded from: classes8.dex */
    public final class a implements ThumbnailSeekBarLoader.e {

        /* compiled from: ThumbnailSeekBar.kt */
        /* renamed from: com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static final class C0901a extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ String $from;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0901a(String str, Bitmap bitmap) {
                super(0);
                this.$from = str;
                this.$bitmap = bitmap;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "[onBitmapDataLoaded] from=" + this.$from + ", bitmap hashCode=" + this.$bitmap.hashCode();
            }
        }

        /* compiled from: ThumbnailSeekBar.kt */
        /* loaded from: classes8.dex */
        public static final class b extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ String $from;
            final /* synthetic */ ThumbnailSeekBar this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str, Bitmap bitmap, ThumbnailSeekBar thumbnailSeekBar) {
                super(0);
                this.$from = str;
                this.$bitmap = bitmap;
                this.this$0 = thumbnailSeekBar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onBitmapDataLoaded] from=");
                sb.append(this.$from);
                sb.append(", not same bitmap bitmap.hashCode=");
                sb.append(this.$bitmap.hashCode());
                sb.append(", progressBitmap.hashCode=");
                Bitmap bitmap = this.this$0.C;
                sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
                return sb.toString();
            }
        }

        /* compiled from: ThumbnailSeekBar.kt */
        /* loaded from: classes8.dex */
        public static final class c extends Lambda implements Function0<String> {
            final /* synthetic */ Bitmap $bitmap;
            final /* synthetic */ String $from;
            final /* synthetic */ ThumbnailSeekBar this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, Bitmap bitmap, ThumbnailSeekBar thumbnailSeekBar) {
                super(0);
                this.$from = str;
                this.$bitmap = bitmap;
                this.this$0 = thumbnailSeekBar;
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                StringBuilder sb = new StringBuilder("[onBitmapDataLoaded] from=");
                sb.append(this.$from);
                sb.append(", set bitmap to progressBitmap, bitmap.hashCode=");
                sb.append(this.$bitmap.hashCode());
                sb.append(", progressBitmap.hashCode=");
                Bitmap bitmap = this.this$0.C;
                sb.append(bitmap != null ? Integer.valueOf(bitmap.hashCode()) : null);
                return sb.toString();
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBarLoader.e
        public final void a(ThumbnailSeekBarLoader.b bVar, String str) {
            Intrinsics.checkNotNullParameter(bVar, "bitmapData");
            Intrinsics.checkNotNullParameter(str, TypedValues.TransitionType.S_FROM);
            Bitmap bitmap = bVar.f14672a;
            if (bi8.i0() || bi8.h0()) {
                kg8.s("ThumbnailSeekBar", 3, null, new C0901a(str, bitmap), 4);
            }
            boolean z = bVar.c;
            ThumbnailSeekBar thumbnailSeekBar = ThumbnailSeekBar.this;
            if (z || !thumbnailSeekBar.f14667a) {
                Bitmap bitmap2 = thumbnailSeekBar.C;
                if (bitmap2 == null) {
                    if (thumbnailSeekBar.f14667a) {
                        thumbnailSeekBar.getProgressAnimation().cancel();
                        thumbnailSeekBar.getProgressAnimation().start();
                    }
                } else if (!Intrinsics.areEqual(bitmap2, bitmap)) {
                    if (bi8.i0() || bi8.h0()) {
                        kg8.s("ThumbnailSeekBar", 3, null, new b(str, bitmap, thumbnailSeekBar), 4);
                    }
                    if (thumbnailSeekBar.f14667a) {
                        Bitmap bitmap3 = thumbnailSeekBar.C;
                        thumbnailSeekBar.D = bitmap3;
                        if (bitmap3 != null) {
                            thumbnailSeekBar.getExpiredProgressAnimation().cancel();
                            thumbnailSeekBar.getExpiredProgressAnimation().removeEndListener(thumbnailSeekBar.j);
                            thumbnailSeekBar.j = new b6m(thumbnailSeekBar, bitmap3);
                            thumbnailSeekBar.getExpiredProgressAnimation().addEndListener(thumbnailSeekBar.j);
                            thumbnailSeekBar.getExpiredProgressAnimation().start();
                        }
                        thumbnailSeekBar.C = null;
                    } else {
                        thumbnailSeekBar.D = null;
                        thumbnailSeekBar.C = null;
                    }
                }
                thumbnailSeekBar.C = bitmap;
                if (bi8.i0() || bi8.h0()) {
                    kg8.s("ThumbnailSeekBar", 3, null, new c(str, bitmap, thumbnailSeekBar), 4);
                }
                thumbnailSeekBar.invalidate();
            }
        }
    }

    /* compiled from: ThumbnailSeekBar.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f14669a;

        static {
            int[] iArr = new int[MeasureMode.values().length];
            try {
                iArr[MeasureMode.VIEW_SIZE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MeasureMode.SLICE_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f14669a = iArr;
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailSeekBar(Context context) {
        this(context, null, 0, 30);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getContentHeight() {
        return (getHeight() - getPaddingTop()) - getPaddingBottom();
    }

    private final int getContentWidth() {
        return (getWidth() - getPaddingStart()) - getPaddingEnd();
    }

    private final Bitmap getDrawingThumbBitmap() {
        Bitmap bitmap = this.g;
        if (bitmap == null) {
            return this.O;
        }
        return bitmap;
    }

    /* access modifiers changed from: private */
    public final COUISpringAnimation getExpiredProgressAnimation() {
        return (COUISpringAnimation) this.w.getValue();
    }

    private final Paint getExpiredProgressPaint() {
        return (Paint) this.u.getValue();
    }

    private final float getItemDrawableRadius() {
        return ((Number) this.W.getValue()).floatValue();
    }

    private final ThumbnailSeekBarLoader.e getOnBitmapLoadedListener() {
        return (ThumbnailSeekBarLoader.e) this.q.getValue();
    }

    private final COUIDynamicAnimation.OnAnimationEndListener getOnThumbAnimationEndListener() {
        return (COUIDynamicAnimation.OnAnimationEndListener) this.i.getValue();
    }

    /* access modifiers changed from: private */
    public final COUISpringAnimation getProgressAnimation() {
        return (COUISpringAnimation) this.t.getValue();
    }

    private final Paint getProgressPaint() {
        return (Paint) this.r.getValue();
    }

    private final COUISpringAnimation getThumbAnimation() {
        return (COUISpringAnimation) this.R.getValue();
    }

    private final ThumbnailSeekBarLoader getThumbnailSeekBarLoader() {
        return (ThumbnailSeekBarLoader) this.x.getValue();
    }

    public final void c() {
        int i;
        int i2;
        int i3;
        int i4;
        Size size = getThumbnailSeekBarLoader().c.a().d;
        int width = size.getWidth();
        int height = size.getHeight();
        int contentWidth = getContentWidth();
        int contentHeight = getContentHeight();
        Rect rect = this.y;
        Rect rect2 = this.z;
        if (contentWidth == 0 || contentHeight == 0 || width == 0 || height == 0) {
            rect2.setEmpty();
            rect.setEmpty();
            return;
        }
        if (this.m == MeasureMode.SLICE_SIZE) {
            i3 = (contentHeight - height) / 2;
            i = height;
            i2 = width;
            i4 = 0;
        } else {
            i2 = Math.min(contentWidth, width);
            i = Math.min(contentHeight, height);
            i4 = (contentWidth - i2) / 2;
            i3 = (contentHeight - i) / 2;
        }
        int paddingStart = getPaddingStart() + i4;
        int paddingTop = getPaddingTop() + i3;
        rect2.set(paddingStart, paddingTop, i2 + paddingStart, i + paddingTop);
        rect.set(0, 0, width, height);
        if (bi8.Y()) {
            kg8.b("ThumbnailSeekBar", 3, "[calculateProgressDrawingRegions] drawingRegion: " + rect2 + ", sampleRegion: " + rect);
        }
    }

    public final void d() {
        int i;
        int i2;
        int i3;
        int i4;
        int contentHeight = (getContentHeight() - this.k) - this.l;
        int paddingTop = getPaddingTop() + this.k;
        this.g0 = paddingTop;
        this.h0 = paddingTop + contentHeight;
        Bitmap drawingThumbBitmap = getDrawingThumbBitmap();
        if (drawingThumbBitmap != null) {
            i = drawingThumbBitmap.getWidth();
        } else {
            i = 0;
        }
        this.i0 = i;
        Bitmap drawingThumbBitmap2 = getDrawingThumbBitmap();
        if (drawingThumbBitmap2 != null) {
            i2 = drawingThumbBitmap2.getHeight();
        } else {
            i2 = 0;
        }
        this.j0 = i2;
        int contentWidth = getContentWidth();
        Rect rect = this.G;
        if (contentWidth == 0 || getContentHeight() == 0 || (i3 = this.i0) == 0 || (i4 = this.j0) == 0) {
            rect.setEmpty();
            return;
        }
        rect.set(0, 0, i3, i4);
        if (bi8.Y()) {
            kg8.b("ThumbnailSeekBar", 3, "[calculateThumbSampleRegion] sampleRegion: " + rect);
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        qi8.d("ThumbnailSeekBardraw");
        Drawable background = getBackground();
        if (background != null) {
            Rect rect = this.V;
            getDrawingRect(rect);
            if (!Intrinsics.areEqual(background.getBounds(), rect)) {
                background.setBounds(rect);
            }
        }
        super.draw(canvas);
        qi8.g();
    }

    public final boolean e(MotionEvent motionEvent, boolean z, boolean z2) {
        if (z) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 2) {
                        j((int) motionEvent.getX());
                        return true;
                    } else if (action != 3) {
                        return true;
                    }
                }
                kg8.b("ThumbnailSeekBar", 3, "[notifyStopTrackingTouch]");
                a.AbstractC0903a onSeekBarChangeListener = getOnSeekBarChangeListener();
                if (onSeekBarChangeListener == null) {
                    return true;
                }
                onSeekBarChangeListener.c(this);
                return true;
            }
            kg8.b("ThumbnailSeekBar", 3, "[notifyStartTrackingTouch]");
            a.AbstractC0903a onSeekBarChangeListener2 = getOnSeekBarChangeListener();
            if (onSeekBarChangeListener2 != null) {
                onSeekBarChangeListener2.b(this);
            }
            j((int) motionEvent.getX());
            return true;
        } else if (z2) {
            return super.onTouchEvent(motionEvent);
        } else {
            return false;
        }
    }

    @MainThread
    public final void f(boolean z) {
        if (!isAttachedToWindow()) {
            return;
        }
        if (z) {
            h();
        } else {
            getThumbnailSeekBarLoader().b("invalidate");
        }
    }

    public final void g(boolean z) {
        Bitmap bitmap;
        ThumbnailSeekBarLoader thumbnailSeekBarLoader = getThumbnailSeekBarLoader();
        if (!Intrinsics.areEqual(thumbnailSeekBarLoader.d, (Object) null)) {
            thumbnailSeekBarLoader.d = null;
            ThumbnailSeekBarLoader.a aVar = thumbnailSeekBarLoader.e;
            if (aVar != null) {
                ThumbnailSeekBarLoader.b bVar = aVar.c;
            }
        }
        ThumbnailSeekBarLoader thumbnailSeekBarLoader2 = getThumbnailSeekBarLoader();
        Job job = thumbnailSeekBarLoader2.g;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        thumbnailSeekBarLoader2.g = null;
        thumbnailSeekBarLoader2.d();
        if (z) {
            this.H.setEmpty();
            this.G.setEmpty();
            this.z.setEmpty();
            this.y.setEmpty();
            if (this.f14667a && (bitmap = this.C) != null) {
                Intrinsics.checkNotNullParameter(bitmap, "bitmap");
                Intrinsics.checkNotNullParameter("recycleSeekbarResources(true)", "reason");
                if (bi8.i0() || bi8.h0()) {
                    kg8.s("ThumbnailSeekBarLoader", 3, null, new ThumbnailSeekBarLoader.d.a("recycleSeekbarResources(true)", bitmap), 4);
                    new Exception().printStackTrace();
                }
                w42.g(bitmap);
            }
            this.C = null;
        }
        Bitmap bitmap2 = this.O;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.O = null;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public int getMax() {
        return this.U;
    }

    public final MeasureMode getMeasureMode() {
        return this.m;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public int getMin() {
        return this.T;
    }

    public a.AbstractC0903a getOnSeekBarChangeListener() {
        return this.p;
    }

    public int getProgress() {
        return this.S;
    }

    public final int getSliceGap() {
        return this.b;
    }

    public final int getSliceHeight() {
        return this.e;
    }

    public final int getSliceMaxCount() {
        return this.c;
    }

    public final c getSliceRetrieverFactory() {
        return getThumbnailSeekBarLoader().b;
    }

    public final Interpolator getSliceRetrieverInterpolator() {
        return getThumbnailSeekBarLoader().f14670a;
    }

    public final int getSliceWidth() {
        return this.d;
    }

    public final int getThumbBottomOffset() {
        return this.l;
    }

    public final Bitmap getThumbContent() {
        return this.g;
    }

    public final int getThumbResourceId() {
        return this.f;
    }

    public final int getThumbTopOffset() {
        return this.k;
    }

    public final void h() {
        boolean z;
        ThumbnailSeekBarLoader.PanelSpecMode panelSpecMode;
        boolean z2;
        boolean z3;
        g(!this.f14667a);
        i();
        if (bi8.i0() || bi8.h0()) {
            kg8.s("ThumbnailSeekBar", 3, null, new e(this), 4);
        }
        ThumbnailSeekBarLoader thumbnailSeekBarLoader = getThumbnailSeekBarLoader();
        boolean z4 = !this.f14667a;
        if (getLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        Size size = new Size((getWidth() - getPaddingStart()) - getPaddingEnd(), (getHeight() - getPaddingTop()) - getPaddingBottom());
        int i = this.b;
        Size size2 = new Size(this.d, this.e);
        int i2 = this.c;
        int i3 = b.f14669a[this.m.ordinal()];
        if (i3 == 1) {
            panelSpecMode = ThumbnailSeekBarLoader.PanelSpecMode.AUTO_SIZE;
        } else if (i3 == 2) {
            panelSpecMode = ThumbnailSeekBarLoader.PanelSpecMode.SLICE_SIZE;
        } else {
            throw new NoWhenBranchMatchedException();
        }
        ThumbnailSeekBarLoader.c cVar = new ThumbnailSeekBarLoader.c(z4, z, size, i, size2, i2, panelSpecMode);
        thumbnailSeekBarLoader.getClass();
        Intrinsics.checkNotNullParameter(cVar, "value");
        if (!Intrinsics.areEqual(thumbnailSeekBarLoader.c, cVar) || thumbnailSeekBarLoader.e == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        thumbnailSeekBarLoader.c = cVar;
        if (z2) {
            Job job = thumbnailSeekBarLoader.g;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            thumbnailSeekBarLoader.g = null;
            thumbnailSeekBarLoader.d();
            ThumbnailSeekBarLoader.f a2 = thumbnailSeekBarLoader.c.a();
            if (a2.f14675a <= 0 || ThumbnailSeekBarLoader.d.a(a2.c) || ThumbnailSeekBarLoader.d.a(a2.d)) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                kg8.e("ThumbnailSeekBarLoader", "[initBitmap] bitmapSpec: " + thumbnailSeekBarLoader.c + ", empty", null);
            } else {
                Size size3 = thumbnailSeekBarLoader.c.a().d;
                Bitmap f = w42.f(size3.getWidth(), size3.getHeight(), Bitmap.Config.ARGB_8888);
                if (f != null) {
                    f.eraseColor(0);
                }
                if (f == null) {
                    f = Bitmap.createBitmap(size3.getWidth(), size3.getHeight(), Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(f, "createBitmap(...)");
                }
                Canvas canvas = new Canvas(f);
                ThumbnailSeekBarLoader.b bVar = new ThumbnailSeekBarLoader.b(f, thumbnailSeekBarLoader.c, false);
                if (bi8.i0() || bi8.h0()) {
                    kg8.s("ThumbnailSeekBarLoader", 3, null, new l6m(f), 4);
                }
                thumbnailSeekBarLoader.e = new ThumbnailSeekBarLoader.a(f, canvas, bVar);
                thumbnailSeekBarLoader.h = true;
                kg8.e("ThumbnailSeekBarLoader", "[initBitmap] bitmapSpec: " + thumbnailSeekBarLoader.c + ", panelSpec: " + thumbnailSeekBarLoader.c.a(), null);
                thumbnailSeekBarLoader.c(thumbnailSeekBarLoader.e, false, "initBitmap");
            }
            thumbnailSeekBarLoader.b("updateBitmapSpec");
        }
        this.c0 = ((Boolean) getThumbnailSeekBarLoader().c.h.getValue()).booleanValue();
        c();
        d();
    }

    public final void i() {
        Bitmap bitmap;
        ThumbnailSeekBarLoader.b bVar;
        Bitmap bitmap2 = this.O;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        if (this.f == 0) {
            bitmap = null;
        } else {
            bitmap = BitmapFactory.decodeResource(getResources(), this.f);
        }
        this.O = bitmap;
        ThumbnailSeekBarLoader thumbnailSeekBarLoader = getThumbnailSeekBarLoader();
        ThumbnailSeekBarLoader.e onBitmapLoadedListener = getOnBitmapLoadedListener();
        if (!Intrinsics.areEqual(thumbnailSeekBarLoader.d, onBitmapLoadedListener)) {
            thumbnailSeekBarLoader.d = onBitmapLoadedListener;
            ThumbnailSeekBarLoader.a aVar = thumbnailSeekBarLoader.e;
            if (aVar != null && (bVar = aVar.c) != null && onBitmapLoadedListener != null) {
                onBitmapLoadedListener.a(bVar, "setBitmapLoader");
            }
        }
    }

    public final void j(int i) {
        boolean z;
        int i2;
        Rect rect = this.z;
        if (!rect.isEmpty()) {
            int coerceIn = RangesKt.coerceIn(i, rect.left, rect.right);
            if (getLayoutDirection() == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                i2 = rect.right;
            } else {
                i2 = rect.left;
            }
            float abs = ((float) Math.abs(coerceIn - i2)) / ((float) rect.width());
            int i3 = this.T;
            int i4 = (int) ((abs * ((float) (this.U - i3))) + ((float) i3));
            if (i4 != this.S) {
                this.S = i4;
                invalidate();
                a.AbstractC0903a onSeekBarChangeListener = getOnSeekBarChangeListener();
                if (onSeekBarChangeListener != null) {
                    onSeekBarChangeListener.a(this, this.S, true);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.c0 = true;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g(true);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Bitmap drawingThumbBitmap;
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        boolean z;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        qi8.d("ThumbnailSeekBaronDraw");
        Rect rect = this.z;
        boolean isEmpty = rect.isEmpty();
        boolean z2 = true;
        Rect rect2 = this.B;
        Rect rect3 = this.A;
        if (isEmpty) {
            rect2.setEmpty();
            rect3.setEmpty();
        } else {
            Bitmap bitmap = this.D;
            if (bitmap == null || bitmap.isRecycled()) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                rect2.setEmpty();
                rect3.setEmpty();
            } else {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                if (Math.min(width, height) <= 0) {
                    rect2.setEmpty();
                    rect3.setEmpty();
                } else {
                    int height2 = rect.height();
                    rect3.set(0, 0, width, height);
                    int i4 = rect.left;
                    int i5 = rect.top;
                    rect2.set(i4, i5, ((int) ((((double) height2) / ((double) height)) * ((double) width))) + i4, height2 + i5);
                }
            }
        }
        int contentWidth = getContentWidth();
        int contentHeight = getContentHeight();
        int width2 = getThumbnailSeekBarLoader().c.a().d.getWidth();
        Rect rect4 = this.G;
        Rect rect5 = this.H;
        if (contentWidth == 0 || contentHeight == 0 || (i = this.i0) == 0 || (i2 = this.j0) == 0 || width2 == 0) {
            rect5.setEmpty();
            rect4.setEmpty();
        } else {
            int i6 = (int) ((((float) ((contentHeight - this.k) - this.l)) / ((float) i2)) * ((float) i));
            int i7 = this.S;
            int i8 = this.T;
            float coerceIn = RangesKt.coerceIn(((float) (i7 - i8)) / ((float) (this.U - i8)), 0.0f, 1.0f);
            if (this.m == MeasureMode.SLICE_SIZE) {
                if (getLayoutDirection() != 1) {
                    z2 = false;
                }
                if (z2) {
                    f2 = ((float) (getWidth() - getPaddingStart())) - (coerceIn * ((float) contentWidth));
                } else {
                    f2 = ((float) getPaddingStart()) + (coerceIn * ((float) contentWidth));
                }
                i3 = (int) f2;
            } else {
                int min = Math.min(contentWidth, width2);
                int i9 = (contentWidth - min) / 2;
                if (getLayoutDirection() != 1) {
                    z2 = false;
                }
                if (z2) {
                    f = ((float) ((getWidth() - getPaddingStart()) - i9)) - (coerceIn * ((float) width2));
                } else {
                    f = ((float) (getPaddingStart() + i9)) + (coerceIn * ((float) width2));
                }
                i3 = (int) f;
                contentWidth = min;
            }
            int i10 = i6 / 2;
            int coerceIn2 = RangesKt.coerceIn(i3 - i10, -i10, RangesKt.coerceAtLeast(contentWidth - i10, 0));
            rect5.set(coerceIn2, this.g0, i6 + coerceIn2, this.h0);
            if (bi8.Y()) {
                kg8.b("ThumbnailSeekBar", 3, "[calculateThumbDrawingRegions] drawingRegion: " + rect5 + ' ');
            }
        }
        int i11 = this.a0;
        int width3 = getWidth();
        Path path = this.F;
        Path path2 = this.E;
        if (!(i11 == width3 && this.b0 == getHeight())) {
            this.a0 = getWidth();
            this.b0 = getHeight();
            path2.reset();
            path2.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), getItemDrawableRadius(), getItemDrawableRadius(), Path.Direction.CW);
            path.reset();
            path.addRoundRect(0.0f, 0.0f, (float) getWidth(), (float) getHeight(), getItemDrawableRadius(), getItemDrawableRadius(), Path.Direction.CW);
        }
        Bitmap bitmap2 = this.C;
        Rect rect6 = this.y;
        if (bitmap2 != null && !rect6.isEmpty() && !rect.isEmpty() && !bitmap2.isRecycled()) {
            getProgressPaint().setAlpha((int) (this.s.getValue() * ((float) 255)));
            canvas.save();
            canvas.clipPath(path2);
            canvas.drawBitmap(bitmap2, rect6, rect, getProgressPaint());
            canvas.restore();
            if (getProgressAnimation().isRunning()) {
                invalidate();
            }
        }
        Bitmap bitmap3 = this.D;
        if (bitmap3 != null && !rect6.isEmpty() && !rect.isEmpty() && !bitmap3.isRecycled() && getExpiredProgressAnimation().isRunning()) {
            getExpiredProgressPaint().setAlpha((int) (this.v.getValue() * ((float) 255)));
            canvas.save();
            canvas.clipPath(path);
            canvas.drawBitmap(bitmap3, rect3, rect2, getExpiredProgressPaint());
            canvas.restore();
            if (getExpiredProgressAnimation().isRunning()) {
                invalidate();
            }
        }
        if ((getThumbAnimation().isRunning() || this.h) && (drawingThumbBitmap = getDrawingThumbBitmap()) != null && !rect4.isEmpty() && !rect5.isEmpty() && !drawingThumbBitmap.isRecycled()) {
            Paint paint = this.P;
            paint.setAlpha((int) (this.Q.getValue() * ((float) 255)));
            canvas.drawBitmap(drawingThumbBitmap, rect4, rect5, paint);
            if (getThumbAnimation().isRunning()) {
                invalidate();
            }
        }
        qi8.g();
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        if (this.c0) {
            if (this.d <= 0 || this.e <= 0 || (i5 = this.c) <= 0 || i5 >= Integer.MAX_VALUE || getContentWidth() <= 0 || getContentHeight() <= 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2) {
                h();
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        super.onMeasure(i, i2);
        if (this.d > 0 && this.e > 0) {
            int paddingEnd = getPaddingEnd() + getPaddingStart();
            int paddingBottom = getPaddingBottom() + getPaddingTop();
            int i5 = this.d + this.b;
            MeasureMode measureMode = this.m;
            int[] iArr = b.f14669a;
            if (iArr[measureMode.ordinal()] == 1) {
                i3 = RangesKt.coerceAtMost(((getMeasuredWidth() - paddingEnd) + this.b) / i5, this.c);
            } else {
                i3 = this.c;
            }
            int coerceAtLeast = RangesKt.coerceAtLeast(((i3 * i5) + paddingEnd) - this.b, 0);
            if (iArr[this.m.ordinal()] == 1) {
                i4 = getMeasuredHeight();
            } else {
                i4 = paddingBottom + this.e;
            }
            setMeasuredDimension(coerceAtLeast, RangesKt.coerceAtLeast(i4, 0));
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.m == MeasureMode.VIEW_SIZE) {
            this.c0 = true;
        }
        c();
        d();
    }

    @Override // android.view.View
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        int action = motionEvent.getAction();
        boolean z2 = true;
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    return e(motionEvent, this.e0, this.f0);
                }
                if (action != 3) {
                    return false;
                }
            }
            boolean e = e(motionEvent, this.e0, this.f0);
            this.e0 = false;
            this.f0 = false;
            return e;
        }
        boolean z3 = this.n;
        if (!z3 || !this.o) {
            z = false;
        } else {
            z = true;
        }
        this.e0 = z;
        if (!z3 || z) {
            z2 = false;
        }
        this.f0 = z2;
        return e(motionEvent, z, z2);
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    @MainThread
    public void setMax(int i) {
        if (this.U != i) {
            this.U = i;
            invalidate();
        }
    }

    @MainThread
    public final void setMeasureMode(MeasureMode measureMode) {
        Intrinsics.checkNotNullParameter(measureMode, "value");
        if (this.m != measureMode) {
            this.c0 = true;
            this.m = measureMode;
            requestLayout();
        }
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    @MainThread
    public void setMin(int i) {
        if (this.T != i) {
            this.T = i;
            invalidate();
        }
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    public void setOnSeekBarChangeListener(a.AbstractC0903a aVar) {
        this.p = aVar;
    }

    @Override // com.oplus.gallery.photo_page.widget.seekbar.a
    @MainThread
    public final void setProgress(int i, boolean z) {
        if (this.S != i) {
            this.S = i;
            invalidate();
            a.AbstractC0903a onSeekBarChangeListener = getOnSeekBarChangeListener();
            if (onSeekBarChangeListener != null) {
                onSeekBarChangeListener.a(this, this.S, z);
            }
        }
    }

    @MainThread
    public final void setSeamlessAnimationEnabled(boolean z) {
        if (this.f14667a != z) {
            this.c0 = true;
            this.f14667a = z;
            requestLayout();
        }
    }

    public final void setSeekable(boolean z) {
        this.o = z;
    }

    @MainThread
    public final void setSliceGap(int i) {
        if (this.b != i) {
            this.c0 = true;
            this.b = i;
            requestLayout();
        }
    }

    @MainThread
    public final void setSliceHeight(int i) {
        if (this.e != i) {
            this.c0 = true;
            this.e = i;
            requestLayout();
        }
    }

    @MainThread
    public final void setSliceMaxCount(int i) {
        if (this.c != i) {
            this.c0 = true;
            this.c = i;
            requestLayout();
        }
    }

    @MainThread
    public final void setSliceRetrieverFactory(c cVar) {
        if (cVar != getThumbnailSeekBarLoader().b) {
            c.a aVar = c.a.f14678a;
            boolean z = true;
            if (cVar == aVar) {
                getThumbnailSeekBarLoader().b = cVar;
                g(!this.f14667a);
                return;
            }
            if (getThumbnailSeekBarLoader().b != aVar) {
                z = false;
            }
            getThumbnailSeekBarLoader().b = cVar;
            f(z);
        }
    }

    @MainThread
    public final void setSliceRetrieverInterpolator(Interpolator interpolator) {
        Intrinsics.checkNotNullParameter(interpolator, "value");
        ThumbnailSeekBarLoader thumbnailSeekBarLoader = getThumbnailSeekBarLoader();
        thumbnailSeekBarLoader.getClass();
        Intrinsics.checkNotNullParameter(interpolator, "<set-?>");
        thumbnailSeekBarLoader.f14670a = interpolator;
        invalidate();
    }

    @MainThread
    public final void setSliceWidth(int i) {
        if (this.d != i) {
            this.c0 = true;
            this.d = i;
            requestLayout();
        }
    }

    @MainThread
    public final void setThumbBottomOffset(int i) {
        if (this.l != i) {
            this.l = i;
            invalidate();
        }
    }

    @MainThread
    public final void setThumbContent(Bitmap bitmap) {
        if (!Intrinsics.areEqual(this.g, bitmap)) {
            if (this.d0) {
                this.g = bitmap;
                return;
            }
            this.d0 = true;
            setThumbResourceId(0);
            this.g = bitmap;
            i();
            invalidate();
            this.d0 = false;
        }
    }

    @MainThread
    public final void setThumbResourceId(int i) {
        if (this.f != i) {
            if (this.d0) {
                this.f = i;
                return;
            }
            this.d0 = true;
            setThumbContent(null);
            this.f = i;
            i();
            invalidate();
            this.d0 = false;
        }
    }

    @MainThread
    public final void setThumbTopOffset(int i) {
        if (this.k != i) {
            this.k = i;
            invalidate();
        }
    }

    @MainThread
    public final void setThumbVisible(boolean z) {
        float f;
        if (this.h != z) {
            this.h = z;
            boolean isAttachedToWindow = isAttachedToWindow();
            int i = 0;
            Paint paint = this.P;
            if (!isAttachedToWindow) {
                if (z) {
                    i = 255;
                }
                paint.setAlpha(i);
            } else if (this.f14667a) {
                float alpha = (float) (paint.getAlpha() / 255);
                if (this.h) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                if (alpha == f) {
                    i = 1;
                }
                if (i != 0) {
                    invalidate();
                    return;
                }
                getThumbAnimation().cancel();
                COUISpringAnimation thumbAnimation = getThumbAnimation();
                thumbAnimation.getSpring().setFinalPosition(f);
                thumbAnimation.setStartValue(alpha);
                thumbAnimation.addEndListener(getOnThumbAnimationEndListener());
                invalidate();
                thumbAnimation.start();
            } else {
                invalidate();
            }
        }
    }

    public final void setUserInputEnabled(boolean z) {
        this.n = z;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailSeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 28);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ThumbnailSeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 24);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ThumbnailSeekBar(android.content.Context r7, android.util.AttributeSet r8, int r9, int r10) {
        /*
        // Method dump skipped, instructions count: 428
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.photo_page.widget.seekbar.ThumbnailSeekBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
