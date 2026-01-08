package com.oplus.gallery.videoeditorpage.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.ch6;
import com.oplus.aiunit.vision.d6a;
import com.oplus.aiunit.vision.hbh;
import com.oplus.aiunit.vision.ibh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.p87;
import com.oplus.aiunit.vision.xa6;
import com.oplus.aiunit.vision.ya6;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.video.VideoClipPlaybackMode;
import com.oplus.gallery.videoeditorpage.video.app.EditorActivity;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* compiled from: PlaySeekBar.kt */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0003%\u0004\u000bR*\u0010\n\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR*\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00028\u0006@FX\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0005\u001a\u0004\b\f\u0010\u0007\"\u0004\b\r\u0010\tR\u001b\u0010\u0014\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R$\u0010\u001c\u001a\u0004\u0018\u00010\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR$\u0010$\u001a\u0004\u0018\u00010\u001d8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006&"}, d2 = {"Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar;", "Landroid/view/View;", "", "value", "b", "I", "getProgress", "()I", "setProgress", "(I)V", "progress", "c", "getMaxProgress", "setMaxProgress", "maxProgress", "Landroid/view/GestureDetector;", "d", "Lkotlin/Lazy;", "getGestureDetector", "()Landroid/view/GestureDetector;", "gestureDetector", "Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$b;", MapBundleKey.MapObjKey.OBJ_SS_ARROW_Z, "Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$b;", "getPlayer", "()Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$b;", "setPlayer", "(Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$b;)V", "player", "Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$c;", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$c;", "getOnSeekBarChangeListener", "()Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$c;", "setOnSeekBarChangeListener", "(Lcom/oplus/gallery/videoeditorpage/widget/PlaySeekBar$c;)V", "onSeekBarChangeListener", com.baidu.mapauto.auth.net.a.b, "videoeditorpage_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class PlaySeekBar extends View {
    public static final /* synthetic */ int B = 0;
    public c A;

    /* renamed from: a  reason: collision with root package name */
    public final float f15888a;
    public int b;
    public int c;
    public final Lazy d;
    public final RectF e;
    public final float f;
    public final float g;
    public float h;
    public final Paint i;
    public final boolean j;
    public float k;
    public final boolean l;
    public final Paint m;
    public final boolean n;
    public final Paint o;
    public float p;
    public float q;
    public final float r;
    public final Paint s;
    public final boolean t;
    public final boolean u;
    public final int v;
    public float w;
    public boolean x;
    public boolean y;
    public b z;

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public final class a implements GestureDetector.OnGestureListener {

        /* compiled from: PlaySeekBar.kt */
        /* renamed from: com.oplus.gallery.videoeditorpage.widget.PlaySeekBar$a$a  reason: collision with other inner class name */
        /* loaded from: classes11.dex */
        public static final class C1048a extends Lambda implements Function0<String> {
            public static final C1048a INSTANCE = new C1048a();

            public C1048a() {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final String invoke() {
                return "ClickGestureProcessor onSingleTapUp";
            }
        }

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            boolean z;
            ViewGroup viewGroup;
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            PlaySeekBar playSeekBar = PlaySeekBar.this;
            b bVar = playSeekBar.z;
            if (bVar != null) {
                z = ((xa6) bVar).f12030a.A.J();
            } else {
                z = false;
            }
            playSeekBar.y = z;
            playSeekBar.setPressed(true);
            playSeekBar.x = true;
            if (playSeekBar.j) {
                playSeekBar.k = 1.5f;
            }
            playSeekBar.w = motionEvent.getX();
            b bVar2 = playSeekBar.z;
            if (bVar2 != null) {
                int intValue = Integer.valueOf((int) (((float) ((xa6) bVar2).f12030a.B.a()) / 1000.0f)).intValue();
                kg8.c("PlaySeekBar", 3, new hbh(playSeekBar, intValue));
                playSeekBar.setProgress(intValue);
            }
            c cVar = playSeekBar.A;
            if (cVar != null) {
                boolean z2 = playSeekBar.y;
                EditorActivity editorActivity = ((ya6) cVar).f12465a;
                if (z2) {
                    int i = EditorActivity.p0;
                    ch6 ch6 = editorActivity.A;
                    if (ch6 != null) {
                        ch6.n0();
                    }
                }
                editorActivity.T.setClickable(false);
            }
            ViewParent parent = playSeekBar.getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            if (viewGroup != null) {
                viewGroup.requestDisallowInterceptTouchEvent(true);
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            Intrinsics.checkNotNullParameter(motionEvent2, "e2");
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            long j;
            Intrinsics.checkNotNullParameter(motionEvent2, "eventMove");
            PlaySeekBar playSeekBar = PlaySeekBar.this;
            if (playSeekBar.x) {
                boolean z = false;
                if (playSeekBar.b(motionEvent2)) {
                    return false;
                }
                float x = motionEvent2.getX();
                int coerceIn = RangesKt.coerceIn(MathKt.roundToInt(((x - playSeekBar.w) / playSeekBar.h) * ((float) playSeekBar.getMaxProgress())) + playSeekBar.getProgress(), 0, playSeekBar.getMaxProgress());
                if (playSeekBar.getProgress() != coerceIn) {
                    playSeekBar.w = x;
                    playSeekBar.setProgress(coerceIn);
                    c onSeekBarChangeListener = playSeekBar.getOnSeekBarChangeListener();
                    if (onSeekBarChangeListener != null) {
                        int progress = playSeekBar.getProgress();
                        EditorActivity editorActivity = ((ya6) onSeekBarChangeListener).f12465a;
                        p87 p87 = editorActivity.B;
                        d6a d6a = p87.b;
                        if (d6a != null) {
                            if (p87.c == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
                                z = true;
                            }
                            if (!z) {
                                d6a = null;
                            }
                            if (d6a != null) {
                                j = d6a.getInPoint();
                                editorActivity.F.b((((long) progress) * 1000) + j, true);
                            }
                        }
                        j = 0;
                        editorActivity.F.b((((long) progress) * 1000) + j, true);
                    }
                }
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            float f;
            long j;
            Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
            kg8.c("PlaySeekBar", 3, C1048a.INSTANCE);
            int i = PlaySeekBar.B;
            PlaySeekBar playSeekBar = PlaySeekBar.this;
            boolean z = false;
            if (playSeekBar.b(motionEvent)) {
                return false;
            }
            boolean z2 = playSeekBar.u;
            float f2 = playSeekBar.r;
            if (z2) {
                f = playSeekBar.h;
            } else {
                f = playSeekBar.h - (((float) 2) * f2);
            }
            playSeekBar.setProgress(RangesKt.coerceIn(MathKt.roundToInt((((motionEvent.getX() - ((float) playSeekBar.getPaddingLeft())) - f2) * ((float) playSeekBar.getMaxProgress())) / f), 0, playSeekBar.getMaxProgress()));
            c onSeekBarChangeListener = playSeekBar.getOnSeekBarChangeListener();
            if (onSeekBarChangeListener != null) {
                int progress = playSeekBar.getProgress();
                EditorActivity editorActivity = ((ya6) onSeekBarChangeListener).f12465a;
                p87 p87 = editorActivity.B;
                d6a d6a = p87.b;
                if (d6a != null) {
                    if (p87.c == VideoClipPlaybackMode.SINGLE_VIDEO_CLIP) {
                        z = true;
                    }
                    if (!z) {
                        d6a = null;
                    }
                    if (d6a != null) {
                        j = d6a.getInPoint();
                        editorActivity.F.b((((long) progress) * 1000) + j, true);
                    }
                }
                j = 0;
                editorActivity.F.b((((long) progress) * 1000) + j, true);
            }
            return true;
        }
    }

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public interface b {
    }

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public interface c {
    }

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public static final class d extends Lambda implements Function0<GestureDetector> {
        final /* synthetic */ Context $context;
        final /* synthetic */ PlaySeekBar this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Context context, PlaySeekBar playSeekBar) {
            super(0);
            this.$context = context;
            this.this$0 = playSeekBar;
        }

        @Override // kotlin.jvm.functions.Function0
        public final GestureDetector invoke() {
            GestureDetector gestureDetector = new GestureDetector(this.$context, new a());
            gestureDetector.setIsLongpressEnabled(false);
            return gestureDetector;
        }
    }

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public static final class e extends Lambda implements Function0<String> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[maxProgress] is same progress, do nothing";
        }
    }

    /* compiled from: PlaySeekBar.kt */
    /* loaded from: classes11.dex */
    public static final class f extends Lambda implements Function0<String> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "[progress] is same progress, do nothing";
        }
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaySeekBar(Context context) {
        this(context, null, 0, 14);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final GestureDetector getGestureDetector() {
        return (GestureDetector) this.d.getValue();
    }

    public final void a() {
        ViewGroup viewGroup;
        kg8.c("PlaySeekBar", 3, ibh.INSTANCE);
        setPressed(false);
        this.x = false;
        this.k = 1.0f;
        invalidate();
        c cVar = this.A;
        if (cVar != null) {
            boolean z = this.y;
            EditorActivity editorActivity = ((ya6) cVar).f12465a;
            if (z) {
                EditorActivity.i0(editorActivity);
                editorActivity.O = System.currentTimeMillis();
            }
            editorActivity.T.setClickable(true);
        }
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        if (viewGroup != null) {
            viewGroup.requestDisallowInterceptTouchEvent(false);
        }
    }

    public final boolean b(MotionEvent motionEvent) {
        float f2 = this.f15888a / ((float) 2);
        if (motionEvent.getX() <= 0.0f || motionEvent.getX() >= ((float) getWidth()) || motionEvent.getY() < (-f2) || motionEvent.getY() > ((float) getHeight()) + f2) {
            return true;
        }
        return false;
    }

    public final RectF c(RectF rectF) {
        boolean z;
        if (this.k == 1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return rectF;
        }
        float height = (rectF.height() * this.k) / 2.0f;
        return new RectF(rectF.left, rectF.centerY() - height, rectF.right, rectF.centerY() + height);
    }

    public final int getMaxProgress() {
        return this.c;
    }

    public final c getOnSeekBarChangeListener() {
        return this.A;
    }

    public final b getPlayer() {
        return this.z;
    }

    public final int getProgress() {
        return this.b;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        RectF rectF;
        float f2;
        float f3;
        float f4;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        boolean z = this.u;
        float f5 = this.r;
        float f6 = this.h;
        if (!z) {
            f6 -= ((float) 2) * f5;
        }
        this.p = ((((float) this.b) * f6) / ((float) this.c)) + this.q;
        RectF rectF2 = this.e;
        boolean z2 = this.j;
        if (z2) {
            rectF = c(rectF2);
        } else {
            rectF = rectF2;
        }
        float f7 = this.g;
        if (z2) {
            f2 = this.k * f7;
        } else {
            f2 = f7;
        }
        canvas.drawRoundRect(rectF, f2, f2, this.i);
        if (this.l) {
            if (z2) {
                f3 = this.k * f7;
            } else {
                f3 = f7;
            }
            if (z) {
                f4 = this.h;
            } else {
                f4 = this.h - (((float) 2) * f5);
            }
            float f8 = this.q;
            RectF rectF3 = new RectF(rectF2.left, rectF2.top, ((((float) 0) * f4) / ((float) this.c)) + f8 + f3, rectF2.bottom);
            if (z2) {
                rectF3 = c(rectF3);
            }
            canvas.drawRoundRect(rectF3, f3, f3, this.m);
        }
        if (this.n) {
            if (z2) {
                f7 *= this.k;
            }
            RectF rectF4 = new RectF(rectF2.left, rectF2.top, this.p, rectF2.bottom);
            if (z2) {
                rectF4 = c(rectF4);
            }
            canvas.drawRoundRect(rectF4, f7, f7, this.o);
        }
        if (z2) {
            f5 *= this.k;
        }
        canvas.drawCircle(this.p, rectF2.centerY(), f5, this.s);
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2 = this.u;
        float f2 = this.f;
        RectF rectF = this.e;
        int i5 = this.v;
        float f3 = this.r;
        if (z2) {
            float f4 = this.g;
            float paddingLeft = (((float) getPaddingLeft()) + f3) - f4;
            float width = (((float) (getWidth() - getPaddingRight())) - f3) + f4;
            float height = ((float) (getHeight() - i5)) - f3;
            this.h = (((float) (getWidth() - getPaddingRight())) - (((float) 2) * f3)) - ((float) getPaddingLeft());
            rectF.set(paddingLeft, height - (f2 / 2.0f), width, (f2 / 2.0f) + height);
            this.q = ((float) getPaddingLeft()) + f3;
            return;
        }
        float height2 = ((float) (getHeight() - i5)) - f3;
        this.h = (float) ((getWidth() - getPaddingRight()) - getPaddingLeft());
        rectF.set((float) getPaddingLeft(), height2 - (f2 / 2.0f), (float) (getWidth() - getPaddingRight()), (f2 / 2.0f) + height2);
        this.q = ((float) getPaddingLeft()) + f3;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int roundToInt = MathKt.roundToInt(this.r * ((float) 2));
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom() + paddingTop + (this.v * 2) + roundToInt;
        if (this.t && (1073741824 != mode || size < paddingBottom)) {
            size = paddingBottom;
        }
        setMeasuredDimension(size2, size);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, NotificationCompat.CATEGORY_EVENT);
        if (!isEnabled()) {
            return false;
        }
        if (b(motionEvent)) {
            if (this.x) {
                a();
            }
            return super.onTouchEvent(motionEvent);
        }
        boolean onTouchEvent = getGestureDetector().onTouchEvent(motionEvent);
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            a();
        }
        return onTouchEvent;
    }

    public final void setMaxProgress(int i) {
        if (this.c != i) {
            this.c = i;
            invalidate();
            return;
        }
        kg8.c("PlaySeekBar", 3, e.INSTANCE);
    }

    public final void setOnSeekBarChangeListener(c cVar) {
        this.A = cVar;
    }

    public final void setPlayer(b bVar) {
        this.z = bVar;
    }

    public final void setProgress(int i) {
        if (this.b != i) {
            this.b = i;
            invalidate();
            return;
        }
        kg8.c("PlaySeekBar", 3, f.INSTANCE);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaySeekBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public PlaySeekBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX INFO: finally extract failed */
    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public PlaySeekBar(android.content.Context r11, android.util.AttributeSet r12, int r13, int r14) {
        /*
        // Method dump skipped, instructions count: 296
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.widget.PlaySeekBar.<init>(android.content.Context, android.util.AttributeSet, int, int):void");
    }
}
