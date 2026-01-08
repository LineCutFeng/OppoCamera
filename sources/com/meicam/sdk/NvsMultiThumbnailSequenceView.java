package com.meicam.sdk;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import com.meicam.sdk.NvsIconGenerator;
import com.oplus.aiunit.vision.fe3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes6.dex */
public class NvsMultiThumbnailSequenceView extends HorizontalScrollView implements NvsIconGenerator.IconCallback {
    private static final String TAG = "Meicam";
    public static final int THUMBNAIL_IMAGE_FILLMODE_ASPECTCROP = 1;
    public static final int THUMBNAIL_IMAGE_FILLMODE_STRETCH = 0;
    private static final int THUMBNAIL_SEQUENCE_FLAGS_CACHED_KEYFRAME_ONLY = 1;
    private static final int THUMBNAIL_SEQUENCE_FLAGS_CACHED_KEYFRAME_ONLY_VALID = 2;
    private static final int THUMBNAIL_SEQUENCE_FLAGS_HDR_TONEMAPPING_SUPPORTED = 4;
    private ContentView m_contentView;
    private ArrayList<ThumbnailSequenceDesc> m_descArray;
    Bitmap m_placeholderBitmap;
    private OnScrollChangeListener m_scrollChangeListener;
    private NvsIconGenerator m_iconGenerator = null;
    private boolean m_scrollEnabled = true;
    private float m_thumbnailAspectRatio = 0.5625f;
    private double m_pixelPerMicrosecond = 7.2E-5d;
    private int m_startPadding = 0;
    private int m_endPadding = 0;
    private int m_thumbnailImageFillMode = 0;
    private long m_maxTimelinePosToScroll = 0;
    private ArrayList<ThumbnailSequence> m_thumbnailSequenceArray = new ArrayList<>();
    private TreeMap<Integer, ThumbnailSequence> m_thumbnailSequenceMap = new TreeMap<>();
    private int m_contentWidth = 0;
    private TreeMap<ThumbnailId, Thumbnail> m_thumbnailMap = new TreeMap<>();
    private int m_maxThumbnailWidth = 0;
    private boolean m_updatingThumbnail = false;

    /* loaded from: classes6.dex */
    public static class ClipImageView extends ImageView {
        private int m_clipWidth;

        public ClipImageView(Context context, int i) {
            super(context);
            this.m_clipWidth = i;
        }

        @Override // android.widget.ImageView, android.view.View
        public void onDraw(Canvas canvas) {
            canvas.clipRect(new Rect(0, 0, this.m_clipWidth, getHeight()));
            super.onDraw(canvas);
        }
    }

    /* loaded from: classes6.dex */
    public class ContentView extends ViewGroup {
        public ContentView(Context context) {
            super(context);
        }

        @Override // android.view.ViewGroup, android.view.View
        public void onLayout(boolean z, int i, int i2, int i3, int i4) {
            NvsMultiThumbnailSequenceView.this.updateThumbnails();
        }

        @Override // android.view.View
        public void onMeasure(int i, int i2) {
            int i3 = NvsMultiThumbnailSequenceView.this.m_contentWidth;
            int mode = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i2);
            if (!(mode == 1073741824 || mode == Integer.MIN_VALUE)) {
                size = NvsMultiThumbnailSequenceView.this.getHeight();
            }
            setMeasuredDimension(View.resolveSizeAndState(Math.max(i3, getSuggestedMinimumWidth()), i, 0), View.resolveSizeAndState(Math.max(size, getSuggestedMinimumHeight()), i2, 0));
        }

        @Override // android.view.View
        public void onSizeChanged(int i, int i2, int i3, int i4) {
            if (i2 != i4) {
                NvsMultiThumbnailSequenceView.this.requestUpdateThumbnailSequenceGeometry();
            }
            super.onSizeChanged(i, i2, i3, i4);
        }

        @Override // android.view.ViewGroup
        public boolean shouldDelayChildPressedState() {
            return false;
        }
    }

    /* loaded from: classes6.dex */
    public interface OnScrollChangeListener {
        void onScrollChanged(NvsMultiThumbnailSequenceView nvsMultiThumbnailSequenceView, int i, int i2);
    }

    /* loaded from: classes6.dex */
    public static class Thumbnail {
        ImageView m_imageView;
        ThumbnailSequence m_owner;
        long m_timestamp = 0;
        long m_iconTaskId = 0;
        boolean m_imageViewUpToDate = false;
        boolean m_touched = false;
    }

    /* loaded from: classes6.dex */
    public static class ThumbnailId implements Comparable<ThumbnailId> {
        public int m_seqIndex;
        public long m_timestamp;

        public ThumbnailId(int i, long j) {
            this.m_seqIndex = i;
            this.m_timestamp = j;
        }

        public int compareTo(ThumbnailId thumbnailId) {
            int i = this.m_seqIndex;
            int i2 = thumbnailId.m_seqIndex;
            if (i < i2) {
                return -1;
            }
            if (i > i2) {
                return 1;
            }
            long j = this.m_timestamp;
            long j2 = thumbnailId.m_timestamp;
            if (j < j2) {
                return -1;
            }
            return j > j2 ? 1 : 0;
        }
    }

    /* loaded from: classes6.dex */
    public static class ThumbnailSequence {
        String m_mediaFilePath;
        int m_index = 0;
        long m_inPoint = 0;
        long m_outPoint = 0;
        long m_trimIn = 0;
        long m_trimDuration = 0;
        boolean m_stillImageHint = false;
        boolean m_onlyDecodeKeyFrame = false;
        boolean m_supportHdr = false;
        public float m_thumbnailAspectRatio = 0.0f;
        int m_flags = 0;
        int m_x = 0;
        int m_width = 0;
        int m_thumbnailWidth = 0;

        public long calcTimestampFromX(int i) {
            return this.m_trimIn + ((long) Math.floor(((((double) (i - this.m_x)) / ((double) this.m_width)) * ((double) this.m_trimDuration)) + 0.5d));
        }
    }

    /* loaded from: classes6.dex */
    public static class ThumbnailSequenceDesc {
        public String mediaFilePath;
        public long inPoint = 0;
        public long outPoint = 4000000;
        public long trimIn = 0;
        public long trimOut = 4000000;
        public boolean stillImageHint = false;
        public boolean onlyDecodeKeyFrame = false;
        public boolean supportHdr = false;
        public float thumbnailAspectRatio = 0.0f;
    }

    public NvsMultiThumbnailSequenceView(Context context) {
        super(context);
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    private void cancelIconTask() {
        NvsIconGenerator nvsIconGenerator = this.m_iconGenerator;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.cancelTask(0);
        }
    }

    private void clearThumbnailSequences() {
        cancelIconTask();
        clearThumbnails();
        this.m_thumbnailSequenceArray.clear();
        this.m_thumbnailSequenceMap.clear();
        this.m_contentWidth = 0;
    }

    private void clearThumbnails() {
        for (Map.Entry<ThumbnailId, Thumbnail> entry : this.m_thumbnailMap.entrySet()) {
            this.m_contentView.removeView(entry.getValue().m_imageView);
        }
        this.m_thumbnailMap.clear();
    }

    private void init(Context context) {
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        ContentView contentView = new ContentView(context);
        this.m_contentView = contentView;
        addView(contentView, new FrameLayout.LayoutParams(-2, -1));
    }

    /* access modifiers changed from: private */
    public void requestUpdateThumbnailSequenceGeometry() {
        new Handler().post(new Runnable() { // from class: com.meicam.sdk.NvsMultiThumbnailSequenceView.1
            @Override // java.lang.Runnable
            public void run() {
                NvsMultiThumbnailSequenceView.this.updateThumbnailSequenceGeometry();
            }
        });
    }

    private boolean setBitmapToThumbnail(Bitmap bitmap, Thumbnail thumbnail) {
        ImageView imageView;
        if (bitmap == null || (imageView = thumbnail.m_imageView) == null) {
            return false;
        }
        imageView.setImageBitmap(bitmap);
        return true;
    }

    private boolean shouldDecodecKeyFrameOnly(String str, long j) {
        NvsAVFileInfo aVFileInfo;
        NvsRational videoStreamFrameRate;
        NvsStreamingContext instance = NvsStreamingContext.getInstance();
        if (instance == null || (aVFileInfo = instance.getAVFileInfo(str)) == null || aVFileInfo.getVideoStreamCount() < 1 || (videoStreamFrameRate = aVFileInfo.getVideoStreamFrameRate(0)) == null || videoStreamFrameRate.den <= 0 || videoStreamFrameRate.num <= 0 || aVFileInfo.getVideoStreamDuration(0) < j) {
            return false;
        }
        int detectVideoFileKeyframeInterval = instance.detectVideoFileKeyframeInterval(str);
        if (detectVideoFileKeyframeInterval == 0) {
            detectVideoFileKeyframeInterval = 30;
        } else if (detectVideoFileKeyframeInterval == 1) {
            return false;
        }
        int i = (int) ((((double) videoStreamFrameRate.den) / ((double) videoStreamFrameRate.num)) * ((double) detectVideoFileKeyframeInterval) * 1000000.0d);
        if (detectVideoFileKeyframeInterval <= 30) {
            return false;
        }
        if (detectVideoFileKeyframeInterval <= 60) {
            if (((double) j) > ((double) i) * 0.8d) {
                return true;
            }
        } else if (detectVideoFileKeyframeInterval <= 100) {
            if (((double) j) > ((double) i) * 0.7d) {
                return true;
            }
        } else if (detectVideoFileKeyframeInterval <= 150) {
            if (((double) j) > ((double) i) * 0.5d) {
                return true;
            }
        } else if (detectVideoFileKeyframeInterval <= 250) {
            if (((double) j) > ((double) i) * 0.3d) {
                return true;
            }
        } else if (((double) j) > ((double) i) * 0.2d) {
            return true;
        }
        return false;
    }

    private void updateKeyframeOnlyModeForThumbnailSequence(ThumbnailSequence thumbnailSequence) {
        int i;
        int i2;
        if (thumbnailSequence.m_supportHdr) {
            thumbnailSequence.m_flags |= 4;
        }
        int i3 = thumbnailSequence.m_flags;
        if ((i3 & 2) == 0) {
            if (thumbnailSequence.m_onlyDecodeKeyFrame) {
                i2 = i3 | 3;
            } else {
                if (shouldDecodecKeyFrameOnly(thumbnailSequence.m_mediaFilePath, Math.max((long) ((((double) thumbnailSequence.m_thumbnailWidth) / this.m_pixelPerMicrosecond) + 0.5d), 1L))) {
                    i = thumbnailSequence.m_flags | 1;
                } else {
                    i = thumbnailSequence.m_flags & -2;
                }
                thumbnailSequence.m_flags = i;
                i2 = thumbnailSequence.m_flags | 2;
            }
            thumbnailSequence.m_flags = i2;
        }
    }

    /* access modifiers changed from: private */
    public void updateThumbnailSequenceGeometry() {
        cancelIconTask();
        clearThumbnails();
        int height = getHeight();
        if (height != 0) {
            this.m_thumbnailSequenceMap.clear();
            int i = this.m_startPadding;
            this.m_maxThumbnailWidth = 0;
            Iterator<ThumbnailSequence> it = this.m_thumbnailSequenceArray.iterator();
            while (it.hasNext()) {
                ThumbnailSequence next = it.next();
                next.m_flags &= -3;
                int floor = ((int) Math.floor((((double) next.m_inPoint) * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding;
                int floor2 = ((int) Math.floor((((double) next.m_outPoint) * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding;
                if (floor2 > floor) {
                    next.m_x = floor;
                    next.m_width = floor2 - floor;
                    float f = next.m_thumbnailAspectRatio;
                    if (f <= 0.0f) {
                        f = this.m_thumbnailAspectRatio;
                    }
                    int floor3 = (int) Math.floor(((double) (((float) height) * f)) + 0.5d);
                    next.m_thumbnailWidth = floor3;
                    int max = Math.max(floor3, 1);
                    next.m_thumbnailWidth = max;
                    this.m_maxThumbnailWidth = Math.max(max, this.m_maxThumbnailWidth);
                    this.m_thumbnailSequenceMap.put(Integer.valueOf(floor), next);
                    i = floor2;
                }
            }
            long j = this.m_maxTimelinePosToScroll;
            if (j <= 0) {
                i += this.m_endPadding;
            } else {
                int floor4 = (int) Math.floor((((double) j) * this.m_pixelPerMicrosecond) + ((double) this.m_startPadding) + 0.5d);
                if (floor4 < i) {
                    i = floor4;
                }
            }
            this.m_contentWidth = i;
            this.m_contentView.layout(0, 0, i, getHeight());
            this.m_contentView.requestLayout();
            if (getScrollX() + getWidth() > this.m_contentWidth) {
                int max2 = Math.max(getScrollX() - ((getScrollX() + getWidth()) - this.m_contentWidth), 0);
                if (max2 != getScrollX()) {
                    scrollTo(max2, 0);
                }
            }
        }
    }

    public int getEndPadding() {
        return this.m_endPadding;
    }

    public long getMaxTimelinePosToScroll() {
        return this.m_maxTimelinePosToScroll;
    }

    public OnScrollChangeListener getOnScrollChangeListenser() {
        NvsUtils.checkFunctionInMainThread();
        return this.m_scrollChangeListener;
    }

    public double getPixelPerMicrosecond() {
        return this.m_pixelPerMicrosecond;
    }

    public boolean getScrollEnabled() {
        return this.m_scrollEnabled;
    }

    public int getStartPadding() {
        return this.m_startPadding;
    }

    public float getThumbnailAspectRatio() {
        return this.m_thumbnailAspectRatio;
    }

    public int getThumbnailImageFillMode() {
        return this.m_thumbnailImageFillMode;
    }

    public ArrayList<ThumbnailSequenceDesc> getThumbnailSequenceDescArray() {
        return this.m_descArray;
    }

    public long mapTimelinePosFromX(int i) {
        NvsUtils.checkFunctionInMainThread();
        return (long) Math.floor((((double) ((getScrollX() + i) - this.m_startPadding)) / this.m_pixelPerMicrosecond) + 0.5d);
    }

    public int mapXFromTimelinePos(long j) {
        NvsUtils.checkFunctionInMainThread();
        return (((int) Math.floor((((double) j) * this.m_pixelPerMicrosecond) + 0.5d)) + this.m_startPadding) - getScrollX();
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!isInEditMode()) {
            NvsIconGenerator nvsIconGenerator = new NvsIconGenerator();
            this.m_iconGenerator = nvsIconGenerator;
            nvsIconGenerator.setIconCallback(this);
        }
    }

    @Override // android.view.View, android.view.ViewGroup
    public void onDetachedFromWindow() {
        cancelIconTask();
        this.m_scrollChangeListener = null;
        NvsIconGenerator nvsIconGenerator = this.m_iconGenerator;
        if (nvsIconGenerator != null) {
            nvsIconGenerator.release();
            this.m_iconGenerator = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // com.meicam.sdk.NvsIconGenerator.IconCallback
    public void onIconReady(Bitmap bitmap, long j, long j2) {
        if (!this.m_updatingThumbnail) {
            updateThumbnails();
        } else {
            new Handler().post(new Runnable() { // from class: com.meicam.sdk.NvsMultiThumbnailSequenceView.2
                @Override // java.lang.Runnable
                public void run() {
                    NvsMultiThumbnailSequenceView.this.updateThumbnails();
                }
            });
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.m_scrollEnabled) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.View, android.view.ViewGroup
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        OnScrollChangeListener onScrollChangeListener = this.m_scrollChangeListener;
        if (onScrollChangeListener != null) {
            onScrollChangeListener.onScrollChanged(this, i, i3);
        }
        updateThumbnails();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.m_scrollEnabled) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void scaleWithAnchor(double d, int i) {
        NvsUtils.checkFunctionInMainThread();
        if (d > 0.0d) {
            long mapTimelinePosFromX = mapTimelinePosFromX(i);
            this.m_pixelPerMicrosecond *= d;
            updateThumbnailSequenceGeometry();
            scrollTo((getScrollX() + mapXFromTimelinePos(mapTimelinePosFromX)) - i, 0);
        }
    }

    public void setEndPadding(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i >= 0 && i != this.m_endPadding) {
            this.m_endPadding = i;
            updateThumbnailSequenceGeometry();
        }
    }

    public void setMaxTimelinePosToScroll(int i) {
        NvsUtils.checkFunctionInMainThread();
        long max = (long) Math.max(i, 0);
        if (max != this.m_maxTimelinePosToScroll) {
            this.m_maxTimelinePosToScroll = max;
            updateThumbnailSequenceGeometry();
        }
    }

    public void setOnScrollChangeListenser(OnScrollChangeListener onScrollChangeListener) {
        NvsUtils.checkFunctionInMainThread();
        this.m_scrollChangeListener = onScrollChangeListener;
    }

    public void setPixelPerMicrosecond(double d) {
        NvsUtils.checkFunctionInMainThread();
        if (d > 0.0d && d != this.m_pixelPerMicrosecond) {
            this.m_pixelPerMicrosecond = d;
            updateThumbnailSequenceGeometry();
        }
    }

    public void setScrollEnabled(boolean z) {
        this.m_scrollEnabled = z;
    }

    public void setStartPadding(int i) {
        NvsUtils.checkFunctionInMainThread();
        if (i >= 0 && i != this.m_startPadding) {
            this.m_startPadding = i;
            updateThumbnailSequenceGeometry();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0010, code lost:
        if (r3 > 10.0f) goto L_0x000a;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void setThumbnailAspectRatio(float r3) {
        /*
            r2 = this;
            com.meicam.sdk.NvsUtils.checkFunctionInMainThread()
            r0 = 1036831949(0x3dcccccd, float:0.1)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 >= 0) goto L_0x000c
        L_0x000a:
            r3 = r0
            goto L_0x0013
        L_0x000c:
            r0 = 1092616192(0x41200000, float:10.0)
            int r1 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r1 <= 0) goto L_0x0013
            goto L_0x000a
        L_0x0013:
            float r0 = r2.m_thumbnailAspectRatio
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            r1 = 981668463(0x3a83126f, float:0.001)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L_0x0022
            return
        L_0x0022:
            r2.m_thumbnailAspectRatio = r3
            r2.updateThumbnailSequenceGeometry()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.meicam.sdk.NvsMultiThumbnailSequenceView.setThumbnailAspectRatio(float):void");
    }

    public void setThumbnailImageFillMode(int i) {
        NvsUtils.checkFunctionInMainThread();
        int i2 = this.m_thumbnailImageFillMode;
        if (!(i2 == 1 || i2 == 0)) {
            this.m_thumbnailImageFillMode = 0;
        }
        if (this.m_thumbnailImageFillMode != i) {
            this.m_thumbnailImageFillMode = i;
            updateThumbnailSequenceGeometry();
        }
    }

    public void setThumbnailSequenceDescArray(ArrayList<ThumbnailSequenceDesc> arrayList) {
        NvsUtils.checkFunctionInMainThread();
        if (arrayList != this.m_descArray) {
            clearThumbnailSequences();
            this.m_placeholderBitmap = null;
            this.m_descArray = arrayList;
            if (arrayList != null) {
                Iterator<ThumbnailSequenceDesc> it = arrayList.iterator();
                int i = 0;
                long j = 0;
                while (it.hasNext()) {
                    ThumbnailSequenceDesc next = it.next();
                    if (next.mediaFilePath != null) {
                        long j2 = next.inPoint;
                        if (j2 >= j && next.outPoint > j2) {
                            long j3 = next.trimIn;
                            if (j3 >= 0 && next.trimOut > j3) {
                                ThumbnailSequence thumbnailSequence = new ThumbnailSequence();
                                thumbnailSequence.m_index = i;
                                thumbnailSequence.m_mediaFilePath = next.mediaFilePath;
                                thumbnailSequence.m_inPoint = next.inPoint;
                                thumbnailSequence.m_outPoint = next.outPoint;
                                long j4 = next.trimIn;
                                thumbnailSequence.m_trimIn = j4;
                                thumbnailSequence.m_trimDuration = next.trimOut - j4;
                                thumbnailSequence.m_stillImageHint = next.stillImageHint;
                                thumbnailSequence.m_onlyDecodeKeyFrame = next.onlyDecodeKeyFrame;
                                thumbnailSequence.m_supportHdr = next.supportHdr;
                                thumbnailSequence.m_thumbnailAspectRatio = next.thumbnailAspectRatio;
                                this.m_thumbnailSequenceArray.add(thumbnailSequence);
                                i++;
                                j = next.outPoint;
                            }
                        }
                    }
                    Log.e(TAG, "Invalid ThumbnailSequenceDesc!");
                }
            }
            updateThumbnailSequenceGeometry();
        }
    }

    public void updateThumbnails() {
        long j;
        int i;
        Drawable drawable;
        Bitmap bitmap;
        int i2;
        boolean z;
        ImageView imageView;
        ImageView.ScaleType scaleType;
        ImageView imageView2;
        if (this.m_iconGenerator != null) {
            if (this.m_thumbnailSequenceMap.isEmpty()) {
                clearThumbnails();
                return;
            }
            int i3 = this.m_maxThumbnailWidth;
            int scrollX = getScrollX();
            int width = getWidth();
            int max = Math.max(scrollX - i3, this.m_startPadding);
            int i4 = width + max + i3;
            if (i4 <= max) {
                clearThumbnails();
                return;
            }
            Integer floorKey = this.m_thumbnailSequenceMap.floorKey(Integer.valueOf(max));
            if (floorKey == null) {
                floorKey = this.m_thumbnailSequenceMap.firstKey();
            }
            for (Map.Entry<Integer, ThumbnailSequence> entry : this.m_thumbnailSequenceMap.tailMap(floorKey).entrySet()) {
                ThumbnailSequence value = entry.getValue();
                int i5 = value.m_x;
                int i6 = value.m_width;
                if (i5 + i6 >= max) {
                    if (i5 >= i4) {
                        break;
                    }
                    if (i5 < max) {
                        int i7 = value.m_thumbnailWidth;
                        i2 = fe3.a(max - i5, i7, i7, i5);
                    } else {
                        i2 = i5;
                    }
                    int i8 = i5 + i6;
                    while (true) {
                        if (i2 >= i8) {
                            z = false;
                            break;
                        } else if (i2 >= i4) {
                            z = true;
                            break;
                        } else {
                            int i9 = value.m_thumbnailWidth;
                            if (i2 + i9 > i8) {
                                i9 = i8 - i2;
                            }
                            long calcTimestampFromX = value.calcTimestampFromX(i2);
                            ThumbnailId thumbnailId = new ThumbnailId(value.m_index, calcTimestampFromX);
                            Thumbnail thumbnail = this.m_thumbnailMap.get(thumbnailId);
                            if (thumbnail == null) {
                                Thumbnail thumbnail2 = new Thumbnail();
                                thumbnail2.m_owner = value;
                                thumbnail2.m_timestamp = calcTimestampFromX;
                                thumbnail2.m_imageViewUpToDate = false;
                                thumbnail2.m_touched = true;
                                this.m_thumbnailMap.put(thumbnailId, thumbnail2);
                                if (i9 == value.m_thumbnailWidth) {
                                    imageView = new ImageView(getContext());
                                } else {
                                    imageView = new ClipImageView(getContext(), i9);
                                }
                                thumbnail2.m_imageView = imageView;
                                int i10 = this.m_thumbnailImageFillMode;
                                if (i10 == 0) {
                                    imageView2 = thumbnail2.m_imageView;
                                    scaleType = ImageView.ScaleType.FIT_XY;
                                } else {
                                    if (i10 == 1) {
                                        imageView2 = thumbnail2.m_imageView;
                                        scaleType = ImageView.ScaleType.CENTER_CROP;
                                    }
                                    this.m_contentView.addView(thumbnail2.m_imageView);
                                    thumbnail2.m_imageView.layout(i2, 0, value.m_thumbnailWidth + i2, this.m_contentView.getHeight());
                                }
                                imageView2.setScaleType(scaleType);
                                this.m_contentView.addView(thumbnail2.m_imageView);
                                thumbnail2.m_imageView.layout(i2, 0, value.m_thumbnailWidth + i2, this.m_contentView.getHeight());
                            } else {
                                thumbnail.m_touched = true;
                            }
                            i2 += i9;
                        }
                    }
                    if (z) {
                        break;
                    }
                }
            }
            this.m_updatingThumbnail = true;
            TreeMap treeMap = new TreeMap();
            Iterator<Map.Entry<ThumbnailId, Thumbnail>> it = this.m_thumbnailMap.entrySet().iterator();
            boolean z2 = false;
            while (it.hasNext()) {
                Map.Entry<ThumbnailId, Thumbnail> next = it.next();
                Thumbnail value2 = next.getValue();
                ImageView imageView3 = value2.m_imageView;
                if (!(imageView3 == null || (drawable = imageView3.getDrawable()) == null || (bitmap = ((BitmapDrawable) drawable).getBitmap()) == null)) {
                    this.m_placeholderBitmap = bitmap;
                }
                if (!value2.m_touched) {
                    long j2 = value2.m_iconTaskId;
                    if (j2 != 0) {
                        this.m_iconGenerator.cancelTask(j2);
                    }
                    this.m_contentView.removeView(value2.m_imageView);
                    it.remove();
                } else {
                    value2.m_touched = false;
                    if (value2.m_imageViewUpToDate) {
                        treeMap.put(next.getKey(), ((BitmapDrawable) value2.m_imageView.getDrawable()).getBitmap());
                    } else {
                        ThumbnailSequence thumbnailSequence = value2.m_owner;
                        if (thumbnailSequence.m_stillImageHint) {
                            j = 0;
                        } else {
                            j = value2.m_timestamp;
                        }
                        updateKeyframeOnlyModeForThumbnailSequence(thumbnailSequence);
                        ThumbnailSequence thumbnailSequence2 = value2.m_owner;
                        int i11 = thumbnailSequence2.m_flags;
                        if ((i11 & 1) != 0) {
                            i = 1;
                        } else {
                            i = 0;
                        }
                        if ((i11 & 4) != 0) {
                            i |= 8;
                        }
                        Bitmap iconFromCache = this.m_iconGenerator.getIconFromCache(thumbnailSequence2.m_mediaFilePath, j, i);
                        if (iconFromCache != null) {
                            treeMap.put(next.getKey(), iconFromCache);
                            if (setBitmapToThumbnail(iconFromCache, value2)) {
                                value2.m_imageViewUpToDate = true;
                                value2.m_iconTaskId = 0;
                            }
                        } else {
                            value2.m_iconTaskId = this.m_iconGenerator.getIcon(value2.m_owner.m_mediaFilePath, j, i);
                            z2 = true;
                        }
                    }
                }
            }
            this.m_updatingThumbnail = false;
            if (z2) {
                if (!treeMap.isEmpty()) {
                    for (Map.Entry<ThumbnailId, Thumbnail> entry2 : this.m_thumbnailMap.entrySet()) {
                        Thumbnail value3 = entry2.getValue();
                        if (!value3.m_imageViewUpToDate) {
                            Map.Entry ceilingEntry = treeMap.ceilingEntry(entry2.getKey());
                            if (ceilingEntry == null) {
                                ceilingEntry = treeMap.lastEntry();
                            }
                            setBitmapToThumbnail((Bitmap) ceilingEntry.getValue(), value3);
                        }
                    }
                } else if (this.m_placeholderBitmap != null) {
                    for (Map.Entry<ThumbnailId, Thumbnail> entry3 : this.m_thumbnailMap.entrySet()) {
                        Thumbnail value4 = entry3.getValue();
                        if (!value4.m_imageViewUpToDate) {
                            setBitmapToThumbnail(this.m_placeholderBitmap, value4);
                        }
                    }
                }
            }
        }
    }

    public NvsMultiThumbnailSequenceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    public NvsMultiThumbnailSequenceView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }

    public NvsMultiThumbnailSequenceView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        NvsUtils.checkFunctionInMainThread();
        init(context);
    }
}
