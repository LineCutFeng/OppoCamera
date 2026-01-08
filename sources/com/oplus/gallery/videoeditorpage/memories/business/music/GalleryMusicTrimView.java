package com.oplus.gallery.videoeditorpage.memories.business.music;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.customview.widget.ExploreByTouchHelper;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.aiunit.vision.d3c;
import com.oplus.aiunit.vision.g4i;
import com.oplus.aiunit.vision.k3c;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.q4l;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import com.oplus.gallery.videoeditorpage.R$string;
import com.oplus.gallery.videoeditorpage.memories.business.music.MusicTrimFragment;
import com.support.seekbar.R$color;
import java.util.List;

/* loaded from: classes11.dex */
public class GalleryMusicTrimView extends View {
    public static final /* synthetic */ int P = 0;
    public b D;
    public a E;

    /* renamed from: a  reason: collision with root package name */
    public int f15650a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public float g;
    public float h;
    public int i;
    public int j;
    public long k;
    public Paint s;
    public Paint t;
    public Rect u;
    public Bitmap v;
    public Rect w;
    public Bitmap x;
    public Bitmap y;
    public float l = 0.0f;
    public float m = 0.0f;
    public int n = 0;
    public float o = -1.0f;
    public float p = -1.0f;
    public int q = 0;
    public int r = 0;
    public float z = 0.0f;
    public boolean A = false;
    public boolean B = false;
    public boolean C = true;
    public final AnimatorSet F = new AnimatorSet();
    public final Interpolator G = PathInterpolatorCompat.create(0.33f, 0.0f, 0.67f, 1.0f);
    public boolean H = false;
    public boolean O = false;

    /* loaded from: classes11.dex */
    public class a extends ExploreByTouchHelper {

        /* renamed from: a  reason: collision with root package name */
        public final View f15651a;

        public a(View view) {
            super(view);
            this.f15651a = view;
        }

        public final Rect getItemBounds(int i) {
            Rect rect = new Rect();
            GalleryMusicTrimView galleryMusicTrimView = GalleryMusicTrimView.this;
            if (i == 1000) {
                float f = galleryMusicTrimView.l;
                int i2 = galleryMusicTrimView.f;
                int i3 = galleryMusicTrimView.b;
                rect.set((((int) f) + i2) - i3, (int) galleryMusicTrimView.g, ((int) f) + i2 + i3, (int) galleryMusicTrimView.h);
            } else if (i == 1001) {
                float f2 = galleryMusicTrimView.m;
                int i4 = galleryMusicTrimView.f;
                int i5 = galleryMusicTrimView.b;
                rect.set((((int) f2) + i4) - i5, (int) galleryMusicTrimView.g, ((int) f2) + i4 + i5, (int) galleryMusicTrimView.h);
            }
            kg8.d("GalleryMusicTrimView", "getItemBounds() id:" + i + " rect:" + rect);
            return rect;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final int getVirtualViewAt(float f, float f2) {
            GalleryMusicTrimView galleryMusicTrimView = GalleryMusicTrimView.this;
            float f3 = f - ((float) galleryMusicTrimView.f);
            int i = Integer.MIN_VALUE;
            if (f3 >= 0.0f && f2 >= 0.0f) {
                View view = this.f15651a;
                if (f3 <= ((float) view.getMeasuredWidth()) && f2 <= ((float) view.getMeasuredHeight())) {
                    float f4 = galleryMusicTrimView.l;
                    int i2 = 1000;
                    if (f4 >= 0.0f) {
                        int i3 = galleryMusicTrimView.j;
                        if (f3 > f4 - ((float) (i3 * 2)) && f3 < ((float) (i3 * 2)) + f4) {
                            i = 1000;
                        }
                    }
                    float f5 = galleryMusicTrimView.m;
                    if (f5 >= 0.0f) {
                        int i4 = galleryMusicTrimView.j;
                        if (f3 > f5 - ((float) (i4 * 2)) && f3 < f5 + ((float) (i4 * 2))) {
                            if (i == 1000) {
                                if (Math.abs(f3 - f4) > Math.abs(f3 - galleryMusicTrimView.m)) {
                                    i2 = 1001;
                                }
                                i = i2;
                            } else {
                                i = 1001;
                            }
                        }
                    }
                    kg8.d("GalleryMusicTrimView", "getVirtualViewAt() ACTION_DOWN x:" + f + " touchedId:" + i);
                }
            }
            return i;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void getVisibleVirtualViews(List<Integer> list) {
            list.add(1000);
            list.add(1001);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper, androidx.core.view.AccessibilityDelegateCompat
        public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoCompat);
            accessibilityNodeInfoCompat.addAction(8192);
            accessibilityNodeInfoCompat.addAction(4096);
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final boolean onPerformActionForVirtualView(int i, int i2, Bundle bundle) {
            return false;
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateEventForVirtualView(int i, AccessibilityEvent accessibilityEvent) {
            if (i != Integer.MIN_VALUE) {
                accessibilityEvent.setClassName(a.class.getName());
                GalleryMusicTrimView galleryMusicTrimView = GalleryMusicTrimView.this;
                if (i == 1000) {
                    accessibilityEvent.setContentDescription(GalleryMusicTrimView.a(galleryMusicTrimView, 1000));
                } else if (i == 1001) {
                    accessibilityEvent.setContentDescription(GalleryMusicTrimView.a(galleryMusicTrimView, 1001));
                }
            } else {
                throw new IllegalArgumentException("Invalid virtual view id");
            }
        }

        @Override // androidx.customview.widget.ExploreByTouchHelper
        public final void onPopulateNodeForVirtualView(int i, @NonNull AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
            if (i != Integer.MIN_VALUE) {
                accessibilityNodeInfoCompat.setClassName(a.class.getName());
                GalleryMusicTrimView galleryMusicTrimView = GalleryMusicTrimView.this;
                if (i == 1000) {
                    accessibilityNodeInfoCompat.setContentDescription(GalleryMusicTrimView.a(galleryMusicTrimView, 1000));
                    accessibilityNodeInfoCompat.setBoundsInParent(getItemBounds(i));
                    accessibilityNodeInfoCompat.addAction(8192);
                    accessibilityNodeInfoCompat.addAction(4096);
                } else if (i == 1001) {
                    accessibilityNodeInfoCompat.setContentDescription(GalleryMusicTrimView.a(galleryMusicTrimView, 1001));
                    accessibilityNodeInfoCompat.setBoundsInParent(getItemBounds(i));
                    accessibilityNodeInfoCompat.addAction(8192);
                    accessibilityNodeInfoCompat.addAction(4096);
                }
            } else {
                throw new IllegalArgumentException("Invalid virtual view id");
            }
        }

        @Override // androidx.core.view.AccessibilityDelegateCompat
        public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
            if (super.performAccessibilityAction(view, i, bundle)) {
                return true;
            }
            if (i == 4096) {
                kg8.d("GalleryMusicTrimView", "performAccessibilityAction() ACTION_SCROLL_FORWARD");
                return true;
            } else if (i != 8192) {
                return false;
            } else {
                kg8.d("GalleryMusicTrimView", "performAccessibilityAction() ACTION_SCROLL_BACKWARD");
                return true;
            }
        }
    }

    /* loaded from: classes11.dex */
    public interface b {
    }

    public GalleryMusicTrimView(Context context) {
        super(context);
        b();
    }

    public static String a(GalleryMusicTrimView galleryMusicTrimView, int i) {
        int i2;
        StringBuilder sb = new StringBuilder();
        int i3 = ((int) galleryMusicTrimView.k) / 1000;
        Context context = galleryMusicTrimView.getContext();
        if (i == 1000) {
            i2 = ((int) ((galleryMusicTrimView.l / ((float) galleryMusicTrimView.q)) * ((float) galleryMusicTrimView.k))) / 1000;
            sb.append(context.getString(R$string.videoeditor_music_trim_start_description));
        } else if (i != 1001) {
            i2 = 0;
        } else {
            i2 = ((int) ((galleryMusicTrimView.m / ((float) galleryMusicTrimView.q)) * ((float) galleryMusicTrimView.k))) / 1000;
            sb.append(context.getString(R$string.videoeditor_music_trim_end_description));
        }
        sb.append(context.getResources().getString(R$string.videoeditor_talkback_seek_bar_duration, Integer.valueOf(i2 / 60), Integer.valueOf(i2 % 60), Integer.valueOf(i3 / 60), Integer.valueOf(i3 % 60)));
        return sb.toString();
    }

    public final void b() {
        this.E = new a(this);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R$dimen.video_editor_trim_seek_line_width);
        this.b = dimensionPixelSize;
        this.c = dimensionPixelSize;
        this.e = getResources().getDimensionPixelSize(R$dimen.video_editor_trim_normal_line_width);
        this.f15650a = getResources().getDimensionPixelSize(R$dimen.video_editor_trim_pos_line_height);
        this.j = getResources().getDimensionPixelSize(R$dimen.video_editor_trim_touch_gap);
        this.f = getResources().getDimensionPixelSize(R$dimen.video_editor_music_trim_padding);
        ColorStateList colorStateList = getResources().getColorStateList(R$color.coui_seekbar_background_selector, getContext().getTheme());
        int color = getContext().getColor(R$color.coui_seekbar_background_color_normal);
        if (colorStateList != null) {
            color = colorStateList.getColorForState(getDrawableState(), color);
        }
        Paint paint = new Paint();
        this.s = paint;
        paint.setStrokeWidth((float) this.e);
        this.s.setColor(color);
        this.s.setAntiAlias(true);
        this.s.setStrokeCap(Paint.Cap.ROUND);
        Paint paint2 = new Paint();
        this.t = paint2;
        paint2.setColor(COUIContextUtil.getAttrColor(getContext(), R$attr.gColorPrimary, com.oplus.gallery.videoeditorpage.R$color.videoeditor_video_editor_theme_red));
        this.t.setAntiAlias(true);
        this.v = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_video_editor_music_trim_seek_pos);
        this.u = new Rect(0, 0, this.v.getWidth(), this.v.getHeight());
        this.x = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_video_editor_music_trim_pos_normal);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_video_editor_music_trim_pos_pressed);
        this.y = decodeResource;
        this.d = Math.max(decodeResource.getWidth() / 2, this.b);
        this.w = new Rect(0, 0, this.y.getWidth(), this.y.getHeight());
        AnimatorSet animatorSet = this.F;
        animatorSet.setInterpolator(this.G);
        ValueAnimator ofInt = ValueAnimator.ofInt(this.c, this.d);
        ofInt.setDuration(183L);
        ofInt.addUpdateListener(new g4i(this, 1));
        animatorSet.play(ofInt);
    }

    public final void c() {
        if (this.O) {
            this.O = false;
            AnimatorSet animatorSet = this.F;
            if (animatorSet.isRunning()) {
                animatorSet.cancel();
            }
            AnimatorSet animatorSet2 = new AnimatorSet();
            animatorSet2.setInterpolator(this.G);
            ValueAnimator ofInt = ValueAnimator.ofInt(this.c, this.b);
            ofInt.setDuration(183L);
            ofInt.addUpdateListener(new q4l(this, 1));
            animatorSet2.play(ofInt);
            animatorSet2.start();
        }
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        a aVar = this.E;
        if (aVar == null || !aVar.dispatchHoverEvent(motionEvent)) {
            return super.dispatchHoverEvent(motionEvent);
        }
        kg8.d("GalleryMusicTrimView", "dispatchHoverEvent()");
        return true;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.l >= 0.0f && this.m >= 0.0f) {
            int i = this.f;
            int i2 = this.r;
            canvas.drawLine(((float) i) + 0.0f, ((float) i2) / 2.0f, (float) (this.q + i), ((float) i2) / 2.0f, this.s);
            this.t.setStrokeWidth((float) this.c);
            float f = this.l;
            int i3 = this.f;
            float f2 = f + ((float) i3);
            int i4 = this.r;
            canvas.drawLine(f2, ((float) i4) / 2.0f, this.m + ((float) i3), ((float) i4) / 2.0f, this.t);
            if (this.C) {
                canvas.drawBitmap(this.v, this.u, new Rect((this.n - (this.v.getWidth() / 2)) + this.f, 0, (this.v.getWidth() / 2) + this.n + this.f, this.r), (Paint) null);
            }
            Rect rect = new Rect((((int) this.l) - (this.y.getWidth() / 2)) + this.f, 0, (this.y.getWidth() / 2) + ((int) this.l) + this.f, this.r);
            if (this.A) {
                canvas.drawBitmap(this.y, this.w, rect, (Paint) null);
            } else {
                canvas.drawBitmap(this.x, this.w, rect, (Paint) null);
            }
            Rect rect2 = new Rect((((int) this.m) - (this.y.getWidth() / 2)) + this.f, 0, (this.y.getWidth() / 2) + ((int) this.m) + this.f, this.r);
            if (this.B) {
                canvas.drawBitmap(this.y, this.w, rect2, (Paint) null);
            } else {
                canvas.drawBitmap(this.x, this.w, rect2, (Paint) null);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0053  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x006a  */
    @Override // android.view.View
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onLayout(boolean r1, int r2, int r3, int r4, int r5) {
        /*
            r0 = this;
            super.onLayout(r1, r2, r3, r4, r5)
            if (r1 == 0) goto L_0x009f
            int r1 = r0.getWidth()
            int r2 = r0.f
            int r2 = r2 * 2
            int r1 = r1 - r2
            r0.q = r1
            int r1 = r0.getHeight()
            r0.r = r1
            int r2 = r0.f15650a
            int r2 = r1 - r2
            float r2 = (float) r2
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
            r0.g = r2
            float r1 = (float) r1
            float r1 = r1 - r2
            r0.h = r1
            float r1 = r0.o
            r2 = 0
            int r3 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            if (r3 < 0) goto L_0x0044
            float r3 = r0.p
            int r4 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r4 >= 0) goto L_0x0032
            goto L_0x0044
        L_0x0032:
            boolean r2 = r0.A
            if (r2 != 0) goto L_0x004b
            boolean r2 = r0.B
            if (r2 != 0) goto L_0x004b
            int r2 = r0.q
            float r2 = (float) r2
            float r1 = r1 * r2
            r0.l = r1
            float r3 = r3 * r2
            r0.m = r3
            goto L_0x004b
        L_0x0044:
            r0.l = r2
            int r1 = r0.q
            float r1 = (float) r1
            r0.m = r1
        L_0x004b:
            long r1 = r0.k
            r3 = 0
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 <= 0) goto L_0x0064
            r3 = 1161527296(0x453b8000, float:3000.0)
            float r1 = (float) r1
            float r3 = r3 / r1
            int r1 = r0.q
            float r1 = (float) r1
            float r3 = r3 * r1
            double r1 = (double) r3
            double r1 = java.lang.Math.ceil(r1)
            int r1 = (int) r1
            r0.i = r1
        L_0x0064:
            int r1 = r0.i
            int r2 = r0.b
            if (r1 >= r2) goto L_0x006c
            r0.i = r2
        L_0x006c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "initViewWidth() mWidth:"
            r1.<init>(r2)
            int r2 = r0.q
            r1.append(r2)
            java.lang.String r2 = " mHeight:"
            r1.append(r2)
            int r2 = r0.r
            r1.append(r2)
            java.lang.String r2 = " mLineStartY:"
            r1.append(r2)
            float r2 = r0.g
            r1.append(r2)
            java.lang.String r2 = " mLineEndY:"
            r1.append(r2)
            float r0 = r0.h
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            java.lang.String r1 = "GalleryMusicTrimView"
            com.oplus.aiunit.vision.kg8.d(r1, r0)
        L_0x009f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.gallery.videoeditorpage.memories.business.music.GalleryMusicTrimView.onLayout(boolean, int, int, int, int):void");
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        float x = motionEvent.getX() - ((float) this.f);
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.z = x;
            StringBuilder sb = new StringBuilder("ACTION_DOWN mActionDownX:");
            sb.append(this.z);
            sb.append(" mTouchGap:");
            d3c.a(sb, this.j, "GalleryMusicTrimView", null);
            float f = this.l;
            if (f >= 0.0f) {
                float f2 = this.z;
                float f3 = (float) (this.j * 2);
                if (f2 > f - f3 && f2 < f + f3) {
                    this.A = true;
                    this.C = false;
                    setPressed(true);
                    invalidate();
                }
            }
            float f4 = this.m;
            if (f4 >= 0.0f) {
                float f5 = this.z;
                float f6 = (float) (this.j * 2);
                if (f5 > f4 - f6 && f5 < f4 + f6) {
                    this.B = true;
                    this.C = false;
                    setPressed(true);
                }
            }
            boolean z2 = this.A;
            if (z2 && this.B) {
                if (Math.abs(this.z - this.l) <= Math.abs(this.z - this.m)) {
                    this.B = false;
                } else {
                    this.A = false;
                }
                invalidate();
            } else if (z2 || this.B) {
                invalidate();
            }
            if (this.A || this.B) {
                z = true;
            }
            this.H = z;
            ViewParent parent = getParent();
            if (parent != null) {
                parent.requestDisallowInterceptTouchEvent(true);
            }
        } else if (action == 1) {
            ViewParent parent2 = getParent();
            if (parent2 != null) {
                parent2.requestDisallowInterceptTouchEvent(false);
            }
            if (this.A || this.B) {
                this.n = (int) this.l;
                b bVar = this.D;
                if (bVar != null) {
                    boolean z3 = this.B;
                    MusicTrimFragment musicTrimFragment = MusicTrimFragment.this;
                    MediaPlayer mediaPlayer = musicTrimFragment.v;
                    if (mediaPlayer != null) {
                        float f7 = musicTrimFragment.B;
                        float f8 = (float) musicTrimFragment.D;
                        int i = (int) (f7 * f8);
                        int i2 = (int) (musicTrimFragment.C * f8);
                        if (z3 && i2 - i > 3000) {
                            int i3 = i2 - 3000;
                            if (!musicTrimFragment.R) {
                                mediaPlayer.seekTo(i3);
                            }
                        } else if (!musicTrimFragment.R) {
                            mediaPlayer.seekTo(i);
                        }
                        if (!musicTrimFragment.v.isPlaying()) {
                            musicTrimFragment.T1(false);
                            musicTrimFragment.Q1();
                            MusicTrimFragment.g gVar = musicTrimFragment.i;
                            if (gVar != null) {
                                gVar.notifyDataSetChanged();
                            }
                            musicTrimFragment.S1(true);
                        }
                    }
                }
            }
            this.A = false;
            this.B = false;
            this.C = true;
            setPressed(false);
            invalidate();
            c();
        } else if (action == 2) {
            StringBuilder sb2 = new StringBuilder("ACTION_MOVE  eventX:");
            sb2.append(x);
            sb2.append(" mTouchLeft:");
            sb2.append(this.A);
            sb2.append(" mTouchRight:");
            k3c.a(sb2, this.B, "GalleryMusicTrimView", null);
            if (Math.abs(x - this.z) > 1.0f) {
                boolean z4 = this.A;
                AnimatorSet animatorSet = this.F;
                if (z4) {
                    kg8.e("GalleryMusicTrimView", "ACTION_MOVE  mTouchLeft", null);
                    if (x <= 0.0f) {
                        this.l = 0.0f;
                    } else {
                        float f9 = this.m - ((float) this.i);
                        if (x >= f9) {
                            this.l = f9;
                        } else {
                            this.l = x;
                        }
                    }
                    invalidate();
                    b bVar2 = this.D;
                    if (bVar2 != null) {
                        ((MusicTrimFragment.b) bVar2).a(this.l / ((float) this.q), -1.0f);
                    }
                    if (this.H) {
                        this.H = false;
                        this.O = true;
                        if (animatorSet.isRunning()) {
                            animatorSet.cancel();
                        }
                        animatorSet.start();
                    }
                } else if (this.B) {
                    kg8.e("GalleryMusicTrimView", "ACTION_MOVE  mTouchRight", null);
                    float f10 = ((float) this.i) + this.l;
                    if (x <= f10) {
                        this.m = f10;
                    } else {
                        float f11 = (float) this.q;
                        if (x >= f11) {
                            this.m = f11;
                        } else {
                            this.m = x;
                        }
                    }
                    invalidate();
                    b bVar3 = this.D;
                    if (bVar3 != null) {
                        ((MusicTrimFragment.b) bVar3).a(-1.0f, this.m / ((float) this.q));
                    }
                    if (this.H) {
                        this.H = false;
                        this.O = true;
                        if (animatorSet.isRunning()) {
                            animatorSet.cancel();
                        }
                        animatorSet.start();
                    }
                }
            }
        } else if (action == 3) {
            c();
        }
        return true;
    }

    public void setSlowMotionChangeListener(b bVar) {
        this.D = bVar;
    }

    public GalleryMusicTrimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b();
    }

    public GalleryMusicTrimView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        b();
    }
}
