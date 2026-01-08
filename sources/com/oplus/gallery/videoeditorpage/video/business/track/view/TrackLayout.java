package com.oplus.gallery.videoeditorpage.video.business.track.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.os.Looper;
import android.os.MessageQueue;
import android.text.Layout;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.GravityCompat;
import com.coui.appcompat.textview.COUITextView;
import com.oplus.aiunit.vision.b21;
import com.oplus.aiunit.vision.bmk;
import com.oplus.aiunit.vision.ebe;
import com.oplus.aiunit.vision.f6a;
import com.oplus.aiunit.vision.fmk;
import com.oplus.aiunit.vision.ju6;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.kk;
import com.oplus.aiunit.vision.nc3;
import com.oplus.aiunit.vision.ogj;
import com.oplus.aiunit.vision.rae;
import com.oplus.aiunit.vision.s3o;
import com.oplus.aiunit.vision.sye;
import com.oplus.aiunit.vision.u9e;
import com.oplus.aiunit.vision.uj2;
import com.oplus.aiunit.vision.wc3;
import com.oplus.aiunit.vision.xmm;
import com.oplus.aiunit.vision.zlk;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$integer;
import com.oplus.gallery.videoeditorpage.R$layout;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.abilities.editengine.interfaces.ScrollMode;
import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import com.oplus.gallery.videoeditorpage.video.business.track.view.d;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Typography;

/* loaded from: classes11.dex */
public class TrackLayout extends FrameLayout implements u9e {
    public static final int f0;
    public static final int g0;
    public static final int h0;
    public FrameLayout H;
    public boolean O;
    public TrackHorizontalScrollView c;
    public ZoomInOutFrameLayout d;
    public ZoomInOutFrameLayout e;
    public ZoomInOutScrollView f;
    public ZoomInOutFrameLayout g;
    public ebe h;
    public ITimeline i;
    public int j;
    public TrackAudioButton k;
    public View l;
    public rae m;
    public ImageButton n;
    public float o;
    public float p;
    public boolean q;
    public f6a s;
    public TimelineView t;
    public ImageView u;
    public COUITextView v;
    public MessageQueue.IdleHandler w;
    public static final int P = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_9);
    public static final float Q = zt4.f13129a.getResources().getFloat(R$dimen.float_0_1);
    public static final float R = zt4.f13129a.getResources().getFloat(R$dimen.float_0_7);
    public static final int S = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_video_track_top_margin);
    public static final int T = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_video_track_added_effect_top_margin);
    public static final int U = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_25);
    public static final int V = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_timeline_axis_offset);
    public static final int W = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_middle_line_width);
    public static final int a0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_add_bg_max_length);
    public static final int b0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_add_icon_total_length);
    public static final int c0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_timeline_axis_effect_offset);
    public static final int d0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_13);
    public static final int e0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_timeline_bottom_margin);
    public static final int i0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_29_5);
    public static final int j0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.dp_15_25);

    /* renamed from: a  reason: collision with root package name */
    public final boolean f15819a = ResourceUtils.e(getContext());
    public final HashMap<VideoLabelType, d> b = new HashMap<>();
    public float r = 1.0f;
    @NonNull
    public ju6 x = new ju6();
    public final Integer y = Integer.valueOf(getContext().getResources().getColor(R$color.videoeditor_add_effect_text_normal, null));
    public final Integer z = Integer.valueOf(getContext().getResources().getColor(R$color.videoeditor_add_effect_text_disable, null));
    public final Drawable A = getResources().getDrawable(R$drawable.videoeditor_effect_track_add, null);
    public final int B = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_add_icon_margin_end);
    public final int C = getContext().getResources().getDimensionPixelSize(R$dimen.videoeditor_add_icon_margin_start);
    public final a D = new a();
    public boolean E = false;
    public Paint F = new Paint();
    public boolean G = false;

    /* loaded from: classes11.dex */
    public class a implements View.OnTouchListener {
        public a() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:21:0x005a, code lost:
            if (r5 < r4) goto L_0x0054;
         */
        @Override // android.view.View.OnTouchListener
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final boolean onTouch(android.view.View r4, android.view.MotionEvent r5) {
            /*
                r3 = this;
                int r4 = r5.getAction()
                r4 = r4 & 255(0xff, float:3.57E-43)
                r0 = 2
                r1 = 0
                if (r4 == r0) goto L_0x000b
                return r1
            L_0x000b:
                int r4 = r5.getPointerCount()
                r0 = 1
                if (r4 <= r0) goto L_0x006b
                int r4 = com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout.P
                com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout r3 = com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout.this
                r3.getClass()
                float r4 = com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout.b(r5)
                float r5 = r3.p
                int r2 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
                if (r2 >= 0) goto L_0x0035
                boolean r2 = r3.q
                if (r2 == 0) goto L_0x0032
                r3.o = r5
                com.oplus.aiunit.vision.xmm r5 = com.oplus.aiunit.vision.xmm.f12190a
                r5.getClass()
                float r5 = com.oplus.aiunit.vision.xmm.d
                r3.r = r5
            L_0x0032:
                r3.q = r1
                goto L_0x0046
            L_0x0035:
                boolean r1 = r3.q
                if (r1 != 0) goto L_0x0044
                r3.o = r5
                com.oplus.aiunit.vision.xmm r5 = com.oplus.aiunit.vision.xmm.f12190a
                r5.getClass()
                float r5 = com.oplus.aiunit.vision.xmm.d
                r3.r = r5
            L_0x0044:
                r3.q = r0
            L_0x0046:
                r3.p = r4
                float r5 = r3.r
                float r5 = r5 * r4
                float r4 = r3.o
                float r5 = r5 / r4
                r4 = 1092616192(0x41200000, float:10.0)
                int r1 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                if (r1 <= 0) goto L_0x0056
            L_0x0054:
                r5 = r4
                goto L_0x005d
            L_0x0056:
                float r4 = com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout.Q
                int r1 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
                if (r1 >= 0) goto L_0x005d
                goto L_0x0054
            L_0x005d:
                com.oplus.aiunit.vision.xmm r4 = com.oplus.aiunit.vision.xmm.f12190a
                r4.getClass()
                com.oplus.aiunit.vision.xmm.d = r5
                com.oplus.aiunit.vision.f6a r3 = r3.s
                if (r3 == 0) goto L_0x006b
                r3.y(r5)
            L_0x006b:
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.video.business.track.view.TrackLayout.a.onTouch(android.view.View, android.view.MotionEvent):boolean");
        }
    }

    /* loaded from: classes11.dex */
    public class b implements ebe {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.ebe
        public final void A(int i, @NonNull ScrollMode scrollMode, boolean z) {
            int i2;
            ebe ebe;
            xmm.f12190a.getClass();
            Intrinsics.checkNotNullParameter(scrollMode, "<set-?>");
            xmm.e = scrollMode;
            TrackLayout trackLayout = TrackLayout.this;
            TimelineView timelineView = trackLayout.t;
            if (trackLayout.f15819a) {
                i2 = trackLayout.j - i;
            } else {
                i2 = i;
            }
            timelineView.scrollTo(i2, 0);
            if (!trackLayout.E) {
                ju6 ju6 = trackLayout.x;
                if ((ju6.d || ju6.e) && (ebe = trackLayout.h) != null) {
                    ebe.A(i, scrollMode, z);
                }
                if (trackLayout.w != null) {
                    Looper.getMainLooper().getQueue().removeIdleHandler(trackLayout.w);
                    trackLayout.w = null;
                }
                trackLayout.f((long) i);
            }
        }

        @Override // com.oplus.aiunit.vision.ebe
        public final void h(@NonNull ScrollMode scrollMode) {
            xmm xmm = xmm.f12190a;
            ScrollMode scrollMode2 = ScrollMode.NONE;
            xmm.getClass();
            Intrinsics.checkNotNullParameter(scrollMode2, "<set-?>");
            xmm.e = scrollMode2;
            TrackLayout trackLayout = TrackLayout.this;
            ebe ebe = trackLayout.h;
            if (ebe != null) {
                ju6 ju6 = trackLayout.x;
                if (ju6.d || ju6.e) {
                    ebe.h(scrollMode);
                }
            }
        }

        @Override // com.oplus.aiunit.vision.ebe
        public final void onBegin() {
            TrackLayout trackLayout = TrackLayout.this;
            ebe ebe = trackLayout.h;
            if (ebe != null) {
                ju6 ju6 = trackLayout.x;
                if (ju6.d || ju6.e) {
                    ebe.onBegin();
                }
            }
        }
    }

    /* loaded from: classes11.dex */
    public class c implements View.OnTouchListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View.OnTouchListener f15822a;

        /* JADX WARN: Incorrect args count in method signature: ()V */
        public c(View.OnTouchListener onTouchListener) {
            this.f15822a = onTouchListener;
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getPointerCount() <= 1) {
                return this.f15822a.onTouch(view, motionEvent);
            }
            TrackLayout trackLayout = TrackLayout.this;
            if (!trackLayout.x.d) {
                return false;
            }
            return trackLayout.D.onTouch(view, motionEvent);
        }
    }

    static {
        int a2 = wc3.a(true);
        f0 = a2;
        int dimensionPixelSize = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_cover_btn_right_margin);
        g0 = dimensionPixelSize;
        h0 = zt4.f13129a.getResources().getDimensionPixelSize(R$dimen.videoeditor_track_video_track_btn_space) + dimensionPixelSize + a2;
    }

    public TrackLayout(@NonNull Context context) {
        super(context);
        e(context);
    }

    public static float b(MotionEvent motionEvent) {
        float x = motionEvent.getX(0) - motionEvent.getX(1);
        float y = motionEvent.getY(0) - motionEvent.getY(1);
        return (float) Math.sqrt((double) ((y * y) + (x * x)));
    }

    private int getMainTrackTopMargin() {
        boolean z;
        boolean z2 = true;
        if (this.g.getChildCount() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.g.getVisibility() != 0) {
            z2 = false;
        }
        if (this.G) {
            return U;
        }
        if (!z2 || !z) {
            return S;
        }
        return T;
    }

    private void setAddEffectTextView(Context context) {
        this.H = new FrameLayout(context);
        this.v = new COUITextView(context);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R$dimen.videoeditor_add_icon_height);
        g(Boolean.valueOf(this.v.isEnabled()));
        this.v.setForceDarkAllowed(false);
        this.v.setClickable(false);
        this.v.setSingleLine(true);
        this.v.setGravity(17);
        this.v.setEllipsize(TextUtils.TruncateAt.END);
        this.v.setTypeface(Typeface.create(Typeface.create(context.getResources().getString(R$string.videoeditor_font_family_oppo_sans_4_0_sc), 0), context.getResources().getInteger(R$integer.font_weight_400), false));
        this.v.setTextSize(2, 8.0f);
        if (this.f15819a) {
            this.v.setGravity(GravityCompat.END);
        } else {
            this.v.setGravity(GravityCompat.START);
        }
        int i = a0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, -2);
        layoutParams.topMargin = ((wc3.b() + (wc3.a(true) + T)) + (((int) (((float) wc3.a(false)) * 0.5f)) - ((dimensionPixelSize / 3) * 2))) - ogj.a(1);
        layoutParams.setMarginStart(((int) (((float) ogj.g) * 0.5f)) + ((int) (((float) W) * 0.5f)));
        layoutParams.setMarginEnd(this.B);
        this.H.addView(this.v, new FrameLayout.LayoutParams(i, -2));
        addView(this.H, layoutParams);
    }

    private void setAddVideoClipBtn(Context context) {
        ImageButton imageButton = new ImageButton(context);
        this.n = imageButton;
        imageButton.setScaleType(ImageView.ScaleType.CENTER_CROP);
        this.n.setBackgroundColor(0);
        this.n.setImageResource(R$drawable.videoeditor_track_add_video_btn_selector);
        int i = i0;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        layoutParams.gravity = GravityCompat.END;
        layoutParams.setMarginEnd(j0);
        layoutParams.topMargin = S + ((wc3.a(true) - i) >> 1);
        addView(this.n, layoutParams);
        this.n.setOnClickListener(new bmk(this, 4));
    }

    private void setEffectTrackScrollView(Context context) {
        ZoomInOutScrollView zoomInOutScrollView = new ZoomInOutScrollView(context);
        this.f = zoomInOutScrollView;
        zoomInOutScrollView.setOverScrollMode(2);
        this.f.setVerticalScrollBarEnabled(false);
        this.f.setHorizontalScrollBarEnabled(false);
        this.f.setFillViewport(true);
        this.f.setMotionEventSplittingEnabled(false);
        this.f.setMinimumHeight(d0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams2.topMargin = wc3.b() + marginLayoutParams.topMargin + marginLayoutParams.height;
        this.d.addView(this.f, marginLayoutParams2);
        setEffectTrackLayout(context);
    }

    private void setTimelineSpanImageView(Context context) {
        ImageView imageView = new ImageView(context);
        this.u = imageView;
        imageView.setImageResource(R$drawable.videoeditor_timeline_axis);
        this.u.setForceDarkAllowed(false);
        int a2 = wc3.a(true);
        int i = V;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (i * 2) + a2);
        layoutParams.topMargin = ((ViewGroup.MarginLayoutParams) this.e.getLayoutParams()).topMargin - i;
        layoutParams.gravity = 1;
        addView(this.u, layoutParams);
    }

    private void setTimelineView(Context context) {
        TimelineView timelineView = new TimelineView(context);
        this.t = timelineView;
        timelineView.setAlpha(R);
        int i = P;
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, i);
        marginLayoutParams.topMargin = (((ViewGroup.MarginLayoutParams) this.e.getLayoutParams()).topMargin - e0) - i;
        addView(this.t, marginLayoutParams);
    }

    private void setTrackHorizontalScrollView(Context context) {
        TrackHorizontalScrollView trackHorizontalScrollView = new TrackHorizontalScrollView(context);
        this.c = trackHorizontalScrollView;
        trackHorizontalScrollView.setOverScrollMode(2);
        this.c.setVerticalScrollBarEnabled(false);
        this.c.setHorizontalScrollBarEnabled(false);
        this.c.setFillViewport(true);
        this.c.setMotionEventSplittingEnabled(false);
        addView(this.c, new ViewGroup.MarginLayoutParams(-2, -1));
        setTrackHorizontalLayout(context);
    }

    public final void a(Canvas canvas, VideoLabelType videoLabelType) {
        Bitmap bitmap;
        d dVar = this.b.get(videoLabelType);
        if (dVar != null) {
            if (videoLabelType != VideoLabelType.CURVE_SPEED_TEMPLATE || this.x.i.h) {
                if (this.F == null) {
                    Paint paint = new Paint();
                    this.F = paint;
                    paint.setAntiAlias(true);
                }
                int mainTrackTopMargin = getMainTrackTopMargin();
                RectF rectF = new RectF(dVar.b);
                float f = (float) mainTrackTopMargin;
                rectF.top += f;
                rectF.bottom += f;
                d.b bVar = dVar.f15830a;
                float f2 = bVar.c + f;
                this.F.setTextSize(bVar.d);
                this.F.setTypeface(d.e);
                this.F.setColor(d.g);
                float f3 = d.f;
                canvas.drawRoundRect(rectF, f3, f3, this.F);
                d.a aVar = dVar.c;
                if (!(aVar == null || (bitmap = aVar.f15831a) == null || bitmap.isRecycled())) {
                    canvas.drawBitmap(bitmap, aVar.b, aVar.c + f, (Paint) null);
                }
                this.F.setStyle(Paint.Style.FILL);
                this.F.setColor(d.d);
                canvas.drawText(bVar.f15832a, bVar.b, f2, this.F);
            }
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public final void dispatchDraw(@NonNull Canvas canvas) {
        super.dispatchDraw(canvas);
        a(canvas, VideoLabelType.DURATION);
        a(canvas, VideoLabelType.CURVE_SPEED_TEMPLATE);
    }

    @Override // android.view.View, android.view.ViewGroup
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction() & 255;
        if (action == 5) {
            float b2 = b(motionEvent);
            this.o = b2;
            this.p = b2;
            xmm.f12190a.getClass();
            this.r = xmm.d;
            f6a f6a = this.s;
            if (f6a != null && this.x.d) {
                f6a.m();
            }
            return true;
        } else if (action != 6) {
            return super.dispatchTouchEvent(motionEvent);
        } else {
            f6a f6a2 = this.s;
            if (f6a2 != null && this.x.d) {
                f6a2.z();
            }
            return true;
        }
    }

    public final void e(Context context) {
        setVisibility(4);
        setTrackHorizontalScrollView(context);
        setAddVideoClipBtn(context);
        setTimelineView(context);
        setTimelineSpanImageView(context);
        setAddEffectTextView(context);
        setClickable(true);
        setMotionEventSplittingEnabled(false);
    }

    /* JADX DEBUG: TODO: convert one arg to string using `String.valueOf()`, args: [(wrap: java.lang.Object : ?: CAST (java.lang.Object) (wrap: java.lang.CharSequence : 0x0047: INVOKE  (r0v10 java.lang.CharSequence A[REMOVE]) = 
      (wrap: java.lang.CharSequence : 0x0043: INVOKE  (r0v9 java.lang.CharSequence A[REMOVE]) = (r0v0 com.coui.appcompat.textview.COUITextView) type: VIRTUAL call: androidx.appcompat.widget.AppCompatTextView.getText():java.lang.CharSequence)
      (0 int)
      (r1v6 int)
     type: INTERFACE call: java.lang.CharSequence.subSequence(int, int):java.lang.CharSequence)), (wrap: char : ?: SGET   kotlin.text.Typography.ellipsis char)] */
    public final void f(long j) {
        String str;
        COUITextView cOUITextView = this.v;
        if (cOUITextView != null && this.H != null && this.i != null) {
            Intrinsics.checkNotNullParameter(cOUITextView, "<this>");
            Layout layout = cOUITextView.getLayout();
            int i = 0;
            if (layout == null) {
                str = cOUITextView.getText().toString();
            } else {
                int lineCount = layout.getLineCount();
                if (lineCount <= 0) {
                    str = cOUITextView.getText().toString();
                } else {
                    int i2 = lineCount - 1;
                    if (layout.getEllipsisCount(i2) > 0) {
                        int ellipsisStart = layout.getEllipsisStart(i2);
                        StringBuilder sb = new StringBuilder();
                        sb.append((Object) cOUITextView.getText().subSequence(0, ellipsisStart));
                        sb.append(Typography.ellipsis);
                        str = sb.toString();
                    } else {
                        str = cOUITextView.getText().toString();
                    }
                }
            }
            xmm xmm = xmm.f12190a;
            long duration = this.i.getDuration();
            Context context = getContext();
            xmm.getClass();
            int e = (int) xmm.e(duration, context);
            int measureText = ((int) this.v.getPaint().measureText(str)) + b0;
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.H.getLayoutParams();
            int i3 = e - measureText;
            int i4 = this.C;
            if (i3 > i4 || i3 < 0) {
                i3 = i4;
            }
            if (e < measureText) {
                layoutParams.width = e;
                measureText = e;
            } else {
                layoutParams.width = a0;
                i = i3;
            }
            int i5 = W;
            int i6 = ((int) (((float) ogj.g) * 0.5f)) + ((int) (((float) i5) * 0.5f));
            long j2 = (((((long) e) - j) - ((long) measureText)) - ((long) i5)) - ((long) i);
            if (j2 <= 0) {
                layoutParams.setMarginStart((int) (((long) i6) + j2));
            } else {
                layoutParams.setMarginStart(i6);
            }
            this.H.setLayoutParams(layoutParams);
            this.H.requestLayout();
        }
    }

    public final void g(Boolean bool) {
        boolean booleanValue = bool.booleanValue();
        Drawable drawable = this.A;
        if (booleanValue) {
            Integer num = this.y;
            drawable.setTint(num.intValue());
            this.v.setTextColor(num.intValue());
        } else {
            Integer num2 = this.z;
            drawable.setTint(num2.intValue());
            this.v.setTextColor(num2.intValue());
        }
        if (this.f15819a) {
            this.v.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, new InsetDrawable(this.A, this.B, 0, this.C, 0), (Drawable) null);
        } else {
            this.v.setCompoundDrawablesWithIntrinsicBounds(new InsetDrawable(this.A, this.C, 0, this.B, 0), (Drawable) null, (Drawable) null, (Drawable) null);
        }
        this.v.setEnabled(bool.booleanValue());
    }

    public int getLayoutScrollX() {
        return this.c.c(this.c.getScrollX());
    }

    public int getLayoutScrollY() {
        return this.f.getScrollY();
    }

    public int getMaxScrollSize() {
        return this.j;
    }

    public final void h() {
        ZoomInOutFrameLayout zoomInOutFrameLayout;
        int i;
        int i2;
        ClipViewWrapper clipViewWrapper;
        nc3 relativeData;
        if (!(this.i == null || (zoomInOutFrameLayout = this.e) == null || zoomInOutFrameLayout.getChildCount() == 0)) {
            int i3 = ogj.g / 2;
            xmm xmm = xmm.f12190a;
            long duration = this.i.getDuration();
            Context context = zt4.f13129a;
            xmm.getClass();
            int e = (int) xmm.e(duration, context);
            for (int i4 = 0; i4 < this.e.getChildCount(); i4++) {
                View childAt = this.e.getChildAt(i4);
                if ((childAt instanceof ClipViewWrapper) && (relativeData = (clipViewWrapper = (ClipViewWrapper) childAt).getRelativeData()) != null) {
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) clipViewWrapper.getLayoutParams();
                    xmm xmm2 = xmm.f12190a;
                    long b2 = relativeData.b();
                    Context context2 = zt4.f13129a;
                    xmm2.getClass();
                    int min = Math.min((int) xmm.e(b2, context2), e);
                    int e2 = ((int) xmm.e(relativeData.e, zt4.f13129a)) + i3;
                    if (e2 != clipViewWrapper.getContentMarginLeft() || min != clipViewWrapper.getContentWidth()) {
                        clipViewWrapper.f(layoutParams, min, e2, layoutParams.topMargin);
                        clipViewWrapper.setLayoutParams(layoutParams);
                    }
                }
            }
            ZoomInOutFrameLayout zoomInOutFrameLayout2 = this.g;
            if (!(zoomInOutFrameLayout2 == null || zoomInOutFrameLayout2.getChildCount() == 0)) {
                for (int i5 = 0; i5 < this.g.getChildCount(); i5++) {
                    View childAt2 = this.g.getChildAt(i5);
                    if (childAt2 instanceof ClipViewWrapper) {
                        ClipViewWrapper clipViewWrapper2 = (ClipViewWrapper) childAt2;
                        if (clipViewWrapper2.C) {
                            f((long) getLayoutScrollX());
                            i = i3;
                            i2 = e;
                        } else {
                            nc3 relativeData2 = clipViewWrapper2.getRelativeData();
                            xmm xmm3 = xmm.f12190a;
                            long j = relativeData2.e;
                            Context context3 = zt4.f13129a;
                            xmm3.getClass();
                            i = ((int) xmm.e(j, context3)) + i3;
                            i2 = Math.min((int) xmm.e(relativeData2.b(), zt4.f13129a), e);
                            if (this.O) {
                                clipViewWrapper2.setVisibility(4);
                            }
                        }
                        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) clipViewWrapper2.getLayoutParams();
                        if (i != clipViewWrapper2.getContentMarginLeft() || i2 != clipViewWrapper2.getContentWidth()) {
                            clipViewWrapper2.f(layoutParams2, i2, i, layoutParams2.topMargin);
                            clipViewWrapper2.setLayoutParams(layoutParams2);
                        }
                    }
                }
            }
        }
    }

    public final void i() {
        boolean z;
        if (this.e == null) {
            kg8.j(3, "TrackLayout", "[updateSubLayout] mMainTrackLayout is null");
            return;
        }
        int mainTrackTopMargin = getMainTrackTopMargin();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.e.getLayoutParams();
        marginLayoutParams.topMargin = mainTrackTopMargin;
        this.e.setLayoutParams(marginLayoutParams);
        boolean z2 = true;
        int a2 = wc3.a(true) + mainTrackTopMargin;
        int a3 = wc3.a(true);
        TrackAudioButton trackAudioButton = this.k;
        int i = f0;
        if (trackAudioButton != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) trackAudioButton.getLayoutParams();
            marginLayoutParams2.setMarginStart(((ogj.g >> 1) - h0) - i);
            this.k.setLayoutParams(marginLayoutParams2);
        }
        View view = this.l;
        if (view != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams3 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
            marginLayoutParams3.setMarginStart(((ogj.g >> 1) - g0) - i);
            this.l.setLayoutParams(marginLayoutParams3);
        }
        ImageButton imageButton = this.n;
        if (imageButton != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams4 = (ViewGroup.MarginLayoutParams) imageButton.getLayoutParams();
            marginLayoutParams4.topMargin = kk.b(a3, marginLayoutParams4.height, 2, mainTrackTopMargin);
            this.n.setLayoutParams(marginLayoutParams4);
        }
        f((long) getLayoutScrollX());
        if (this.u != null) {
            if (this.g.getChildCount() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (this.g.getVisibility() != 0) {
                z2 = false;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams5 = (ViewGroup.MarginLayoutParams) this.u.getLayoutParams();
            int i2 = V;
            marginLayoutParams5.topMargin = mainTrackTopMargin - i2;
            int i3 = (i2 * 2) + a3;
            if (z2 && z) {
                i3 = c0 + i2 + a3;
            }
            marginLayoutParams5.height = i3;
            this.u.setLayoutParams(marginLayoutParams5);
        }
        ViewGroup.MarginLayoutParams marginLayoutParams6 = (ViewGroup.MarginLayoutParams) this.f.getLayoutParams();
        marginLayoutParams6.topMargin = wc3.b() + a2;
        this.f.setLayoutParams(marginLayoutParams6);
        ViewGroup.MarginLayoutParams marginLayoutParams7 = (ViewGroup.MarginLayoutParams) this.t.getLayoutParams();
        marginLayoutParams7.topMargin = (mainTrackTopMargin - e0) - marginLayoutParams7.height;
        this.t.setLayoutParams(marginLayoutParams7);
        h();
    }

    public final void j(boolean z, boolean z2) {
        if (this.e == null) {
            kg8.l("TrackLayout", 3, "[updateSubLayout] mMainTrackLayout is null", null);
            return;
        }
        this.G = z;
        this.O = z2;
        ZoomInOutFrameLayout zoomInOutFrameLayout = this.g;
        if (zoomInOutFrameLayout != null) {
            int i = 8;
            if (z) {
                zoomInOutFrameLayout.setVisibility(8);
            } else {
                if (this.x.l) {
                    i = 0;
                }
                zoomInOutFrameLayout.setVisibility(i);
            }
        }
        i();
    }

    public final void k(ITimeline iTimeline) {
        this.i = iTimeline;
        if (iTimeline != null) {
            int f = (int) xmm.f(iTimeline.getDuration());
            this.j = f;
            if (xmm.c((long) f) > this.i.getDuration()) {
                this.j--;
            }
            post(new sye(this, 10));
        }
    }

    public final void l(@NonNull ju6 ju6) {
        kg8.b("TrackLayout", 3, "[updateTrackConfig] trackConfig:" + ju6);
        this.x = ju6;
        TrackAudioButton trackAudioButton = this.k;
        int i = 8;
        if (trackAudioButton != null) {
            if (ju6.f6051a) {
                post(new b21(this, 6));
            } else {
                trackAudioButton.setVisibility(8);
            }
        }
        View view = this.l;
        if (view != null) {
            if (this.x.b) {
                post(new fmk(this, 6));
            } else {
                view.setVisibility(8);
            }
        }
        ImageButton imageButton = this.n;
        if (imageButton != null) {
            if (this.x.c) {
                post(new s3o(this, 14));
            } else {
                imageButton.setVisibility(8);
            }
        }
        ZoomInOutFrameLayout zoomInOutFrameLayout = this.g;
        if (zoomInOutFrameLayout != null) {
            if (this.x.l) {
                i = 0;
            }
            zoomInOutFrameLayout.setVisibility(i);
        }
        for (int i2 = 0; i2 < this.e.getChildCount(); i2++) {
            View childAt = this.e.getChildAt(i2);
            if (childAt instanceof ClipViewWrapper) {
                ClipViewWrapper clipViewWrapper = (ClipViewWrapper) childAt;
                clipViewWrapper.D = this.x.i;
                clipViewWrapper.d();
            }
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() > 1) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z;
        if (this.x.d) {
            z = this.D.onTouch(this, motionEvent);
        } else {
            z = false;
        }
        if (z || super.onTouchEvent(motionEvent)) {
            return true;
        }
        return false;
    }

    public void setClipScaleListener(f6a f6a) {
        this.s = f6a;
    }

    public void setEffectTrackLayout(Context context) {
        int i;
        this.g = new ZoomInOutFrameLayout(context);
        this.f.addView(this.g, new ViewGroup.MarginLayoutParams(-1, -2));
        ZoomInOutFrameLayout zoomInOutFrameLayout = this.g;
        if (this.x.l) {
            i = 0;
        } else {
            i = 8;
        }
        zoomInOutFrameLayout.setVisibility(i);
    }

    public void setIsClipLongPress(boolean z) {
        this.E = z;
    }

    public void setMainTrackLayout(Context context) {
        this.e = new ZoomInOutFrameLayout(context);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
        marginLayoutParams.topMargin = S;
        marginLayoutParams.height = wc3.a(true);
        this.d.addView(this.e, marginLayoutParams);
        this.k = new TrackAudioButton(getContext());
        int i = f0;
        ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(i, i);
        marginLayoutParams2.setMarginStart(((ogj.g >> 1) - h0) - i);
        this.k.setOnClickListener(new zlk(this, 7));
        this.k.setVisibility(0);
        this.e.addView(this.k, marginLayoutParams2);
        this.l = View.inflate(getContext(), R$layout.videoeditor_view_settings_cover_btn, null);
        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(i, i);
        marginLayoutParams3.setMarginStart(((ogj.g >> 1) - g0) - i);
        this.l.setOnClickListener(new uj2(this, 6));
        this.l.setVisibility(0);
        this.e.addView(this.l, marginLayoutParams3);
    }

    public void setOnMainTrackIconClickListener(rae rae) {
        this.m = rae;
    }

    public void setOnScrollingListener(ebe ebe) {
        this.h = ebe;
        this.c.setOnScrollingListener(new b());
        this.f.setOnScrollingListener(this.h);
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        c cVar;
        if (onTouchListener != null) {
            cVar = new c(onTouchListener);
        } else {
            cVar = null;
        }
        this.f.setOnTouchListener(cVar);
        this.c.setOnTouchListener(cVar);
    }

    public void setTrackHorizontalLayout(Context context) {
        this.d = new ZoomInOutFrameLayout(context);
        this.c.addView(this.d, new ViewGroup.MarginLayoutParams(-2, -1));
        setMainTrackLayout(context);
        setEffectTrackScrollView(context);
    }

    public TrackLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        e(context);
    }

    public TrackLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        e(context);
    }

    @Override // com.oplus.aiunit.vision.u9e
    public final void d(nc3 nc3) {
    }

    @Override // com.oplus.aiunit.vision.u9e
    public final void c(ClipViewWrapper clipViewWrapper, int i, int i2, int i3, int i4, long j) {
    }
}
