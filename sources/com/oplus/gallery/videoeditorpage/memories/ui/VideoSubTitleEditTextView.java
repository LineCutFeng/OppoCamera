package com.oplus.gallery.videoeditorpage.memories.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.oplus.gallery.foundation.util.systemcore.ResourceUtils;
import com.oplus.gallery.framework.abilities.videoedit.data.SubTitleInfo;
import com.oplus.gallery.videoeditorpage.R$color;
import com.oplus.gallery.videoeditorpage.R$dimen;
import com.oplus.gallery.videoeditorpage.R$drawable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes11.dex */
public class VideoSubTitleEditTextView extends View {
    public GestureDetector b;
    public Bitmap f;
    public float l;
    public float m;
    public int n;

    /* renamed from: a  reason: collision with root package name */
    public final Rect f15687a = new Rect();
    public final RectF c = new RectF();
    public final ArrayList d = new ArrayList();
    public final Paint e = new Paint();
    public int g = 0;
    public int h = -1;
    public boolean i = false;
    public boolean j = false;
    public boolean k = false;
    public final a o = new a();

    /* loaded from: classes11.dex */
    public interface b {
    }

    public VideoSubTitleEditTextView(Context context) {
        super(context);
        a();
    }

    public final void a() {
        setForceDarkAllowed(false);
        setVisibility(8);
        this.b = new GestureDetector(getContext(), this.o);
        Bitmap decodeResource = BitmapFactory.decodeResource(getResources(), R$drawable.videoeditor_editor_subtitle_delete_button);
        this.f = decodeResource;
        this.l = ((float) decodeResource.getHeight()) / 2.0f;
        this.m = ((float) this.f.getWidth()) / 2.0f;
        this.g = getResources().getDimensionPixelSize(R$dimen.video_editor_subtitle_rect_larger);
        getResources().getColor(R$color.videoeditor_video_editor_background_color, null);
        this.n = getResources().getColor(R$color.videoeditor_subtitle_shadow_color, null);
        Paint paint = this.e;
        paint.setColor(-1);
        paint.setAntiAlias(true);
        paint.setStrokeWidth(3.0f);
        paint.setStyle(Paint.Style.STROKE);
        paint.setShadowLayer(2.0f, 0.0f, 0.0f, this.n);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList;
        List<PointF> fourPointPos;
        super.onDraw(canvas);
        if (this.k && this.h >= 0 && (arrayList = this.d) != null) {
            int size = arrayList.size();
            int i = this.h;
            if (size >= i + 1 && (fourPointPos = ((SubTitleInfo) arrayList.get(i)).getFourPointPos()) != null && fourPointPos.size() == 4) {
                int i2 = ((int) fourPointPos.get(0).x) - this.g;
                int i3 = ((int) fourPointPos.get(0).y) - this.g;
                int i4 = ((int) fourPointPos.get(2).x) + this.g;
                int i5 = ((int) fourPointPos.get(2).y) + this.g;
                Rect rect = this.f15687a;
                rect.set(i2, i3, i4, i5);
                Paint paint = this.e;
                canvas.drawRect(rect, paint);
                boolean e = ResourceUtils.e(getContext());
                RectF rectF = this.c;
                if (e) {
                    canvas.drawBitmap(this.f, (fourPointPos.get(3).x - this.m) + ((float) this.g), (fourPointPos.get(3).y - this.l) - ((float) this.g), paint);
                    rectF.set((fourPointPos.get(3).x - this.m) + ((float) this.g), (fourPointPos.get(3).y - this.l) - ((float) this.g), fourPointPos.get(3).x + this.m + ((float) this.g), (fourPointPos.get(3).y + this.l) - ((float) this.g));
                    return;
                }
                canvas.drawBitmap(this.f, (fourPointPos.get(0).x - this.m) - ((float) this.g), (fourPointPos.get(0).y - this.l) - ((float) this.g), paint);
                rectF.set((fourPointPos.get(0).x - this.m) - ((float) this.g), (fourPointPos.get(0).y - this.l) - ((float) this.g), (fourPointPos.get(0).x + this.m) - ((float) this.g), (fourPointPos.get(0).y + this.l) - ((float) this.g));
            }
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return this.b.onTouchEvent(motionEvent);
    }

    public void setCurrentEditorSubTitle(long j) {
        ArrayList arrayList = this.d;
        if (arrayList != null && arrayList.size() > 0 && j > 0) {
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((SubTitleInfo) it.next()).getSubTitleIndex() == j) {
                    this.h = i;
                    this.k = true;
                    invalidate();
                    return;
                }
                i++;
            }
        }
    }

    public void setDrawSubTitleList(List<SubTitleInfo> list) {
        ArrayList arrayList = this.d;
        arrayList.clear();
        if (list == null || list.size() <= 0) {
            this.k = false;
        } else {
            arrayList.addAll(list);
        }
        invalidate();
    }

    public VideoSubTitleEditTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }

    public VideoSubTitleEditTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        a();
    }

    /* loaded from: classes11.dex */
    public class a implements GestureDetector.OnGestureListener {
        public a() {
        }

        public final boolean a(List<PointF> list, float f, float f2) {
            if (list == null || list.size() != 4) {
                return false;
            }
            Region region = new Region();
            VideoSubTitleEditTextView videoSubTitleEditTextView = VideoSubTitleEditTextView.this;
            region.set(new Rect(((int) list.get(0).x) - videoSubTitleEditTextView.g, ((int) list.get(0).y) - videoSubTitleEditTextView.g, ((int) list.get(2).x) + videoSubTitleEditTextView.g, ((int) list.get(2).y) + videoSubTitleEditTextView.g));
            return region.contains((int) f, (int) f2);
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onDown(MotionEvent motionEvent) {
            ArrayList arrayList;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            VideoSubTitleEditTextView videoSubTitleEditTextView = VideoSubTitleEditTextView.this;
            boolean contains = videoSubTitleEditTextView.c.contains(x, y);
            videoSubTitleEditTextView.j = contains;
            if (contains || (arrayList = videoSubTitleEditTextView.d) == null || arrayList.size() <= 0) {
                return true;
            }
            if (videoSubTitleEditTextView.k) {
                videoSubTitleEditTextView.i = a(((SubTitleInfo) arrayList.get(videoSubTitleEditTextView.h)).getFourPointPos(), x, y);
                return true;
            }
            Iterator it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                boolean a2 = a(((SubTitleInfo) it.next()).getFourPointPos(), x, y);
                videoSubTitleEditTextView.i = a2;
                if (a2) {
                    videoSubTitleEditTextView.h = i;
                    return true;
                }
                i++;
            }
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            return false;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
            ArrayList arrayList;
            VideoSubTitleEditTextView videoSubTitleEditTextView = VideoSubTitleEditTextView.this;
            if (!videoSubTitleEditTextView.i || !videoSubTitleEditTextView.k || (arrayList = videoSubTitleEditTextView.d) == null) {
                return true;
            }
            int size = arrayList.size();
            int i = videoSubTitleEditTextView.h;
            if (size < i + 1) {
                return true;
            }
            List<PointF> fourPointPos = ((SubTitleInfo) arrayList.get(i)).getFourPointPos();
            PointF pointF = new PointF();
            pointF.x = (fourPointPos.get(0).x + fourPointPos.get(2).x) / 2.0f;
            pointF.y = (fourPointPos.get(0).y + fourPointPos.get(2).y) / 2.0f;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final boolean onSingleTapUp(MotionEvent motionEvent) {
            ArrayList arrayList;
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            VideoSubTitleEditTextView videoSubTitleEditTextView = VideoSubTitleEditTextView.this;
            boolean z = videoSubTitleEditTextView.j;
            RectF rectF = videoSubTitleEditTextView.c;
            if (z) {
                if (rectF.contains(x, y) && (arrayList = videoSubTitleEditTextView.d) != null) {
                    int size = arrayList.size();
                    int i = videoSubTitleEditTextView.h;
                    if (size >= i + 1) {
                        ((SubTitleInfo) arrayList.get(i)).getSubTitleIndex();
                        throw null;
                    }
                }
            } else if (videoSubTitleEditTextView.i) {
                if (!videoSubTitleEditTextView.k) {
                    videoSubTitleEditTextView.k = true;
                    videoSubTitleEditTextView.invalidate();
                }
            } else if (videoSubTitleEditTextView.k) {
                videoSubTitleEditTextView.k = false;
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                videoSubTitleEditTextView.invalidate();
            }
            videoSubTitleEditTextView.i = false;
            return true;
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onLongPress(MotionEvent motionEvent) {
        }

        @Override // android.view.GestureDetector.OnGestureListener
        public final void onShowPress(MotionEvent motionEvent) {
        }
    }

    public void setOnSubTitleTouchListener(b bVar) {
    }
}
