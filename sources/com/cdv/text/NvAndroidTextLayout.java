package com.cdv.text;

import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.os.Build;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import com.cdv.utils.NvAndroidEncryptStringUtil;
import com.oplus.aiunit.vision.jnd;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import java.lang.Character;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

/* loaded from: classes5.dex */
public class NvAndroidTextLayout {
    public static final int AlignBottom = 64;
    public static final int AlignHCenter = 4;
    public static final int AlignJustify = 8;
    public static final int AlignLeft = 1;
    public static final int AlignRight = 2;
    public static final int AlignTop = 32;
    public static final int AlignVCenter = 128;
    private static final String TAG = "NvAndroidTextLayout";
    private static final boolean m_verbose = false;
    private int m_align;
    private TextPaint m_defaultPaint;
    private String m_fontFamilyName;
    private ArrayList<ArrayList<GlyphInfo>> m_glyphLines;
    private RectF[] m_glyphLinesBounding;
    private float m_hozUnderlineInterval;
    private int m_innerAlign;
    private StaticLayout m_layout;
    private ArrayList<LayoutSpanSegment> m_layoutSpanSegments;
    private float m_lineSpacing;
    private boolean m_measureBoundingOnly;
    private String m_plainText;
    private boolean m_strikeOut;
    private ArrayList<StrikeOutSegment> m_strikeOutSegments;
    private float m_strikeOutWidth;
    private SpannableString m_text;
    private RectF m_textBounding;
    private boolean m_underline;
    private float m_underlineWidth;
    private boolean m_verticalText;
    private ArrayList<VisualSpanSegment> m_visualSpanSegments;
    private float m_yOffset = 0.0f;
    private boolean m_glyphInfoPrepared = false;

    /* loaded from: classes5.dex */
    public class CustomTypefaceSpan extends TypefaceSpan {
        private int m_italic;
        private Typeface m_typeface;
        private int m_weight;

        public CustomTypefaceSpan(Typeface typeface, int i, int i2) {
            super("");
            this.m_typeface = typeface;
            this.m_weight = i;
            this.m_italic = i2;
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            textPaint.setTypeface(this.m_typeface);
            NvAndroidTextLayout.this.amendSpanPaint(textPaint, this.m_weight, this.m_italic);
        }

        @Override // android.text.style.TypefaceSpan, android.text.style.MetricAffectingSpan
        public void updateMeasureState(TextPaint textPaint) {
            textPaint.setTypeface(this.m_typeface);
            NvAndroidTextLayout.this.amendSpanPaint(textPaint, this.m_weight, this.m_italic);
        }
    }

    /* loaded from: classes5.dex */
    public static class GlyphInfo {
        public RectF bounding;
        public Path glyphPath;
        Paint paint;
        public PointF pos;
        StrikeOutSegment strikeOutSegment;
        VisualSpanSegment visualSpanSegment;
        public boolean colorGlyph = false;
        public boolean noShape = false;
        public boolean decorativeGlyph = false;
        public boolean mayHaveContextualForm = false;
        public boolean isRtl = false;
        public int startCharIdx = 0;
        public int endCharIdx = 0;
        public int lineStart = 0;
        public int lineEnd = 0;
        boolean underline = false;
        boolean strikeOut = false;
        float fontAscent = -1.0f;
        float fontDescent = -1.0f;
    }

    /* loaded from: classes5.dex */
    public static class InternalGlyphInfo {
        public float advance;
        public int endCharIdx;
        public boolean isRtl;
        public Paint paint;
        public float primaryHorizontal;
        public float secondaryHorizontal;
        public int startCharIdx;
        public boolean strikeOut;
        public boolean underline;

        private InternalGlyphInfo() {
        }
    }

    /* loaded from: classes5.dex */
    public static class LayoutSpanSegment {
        int end;
        Paint paint;
        int start;
        Typeface typeface;
        float fontSizeRatio = 1.0f;
        int weight = -1;
        int italic = -1;
        int underline = -1;
        int strikeOut = -1;

        public LayoutSpanSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    /* loaded from: classes5.dex */
    public static class LineGlyphPositioner {
        boolean allLtr;
        int glyphIndexInLine = 0;
        ArrayList<InternalGlyphInfo> lineInternalGlyphInfoArray;
        int paragraphDirection;

        public LineGlyphPositioner(ArrayList<InternalGlyphInfo> arrayList, int i, boolean z) {
            this.lineInternalGlyphInfoArray = arrayList;
            this.paragraphDirection = i;
            this.allLtr = z;
        }

        private float internalNextGlyphPosition() {
            InternalGlyphInfo internalGlyphInfo = this.lineInternalGlyphInfoArray.get(this.glyphIndexInLine);
            if (this.allLtr) {
                return internalGlyphInfo.primaryHorizontal;
            }
            float f = internalGlyphInfo.primaryHorizontal;
            float f2 = internalGlyphInfo.secondaryHorizontal;
            if (f != f2) {
                boolean z = internalGlyphInfo.isRtl;
                int i = this.paragraphDirection;
                if (!z) {
                    if (i == 1) {
                        return f;
                    }
                    return f2;
                } else if (i == 1) {
                    return f2 - internalGlyphInfo.advance;
                }
            } else if (!internalGlyphInfo.isRtl) {
                return f;
            }
            return f - internalGlyphInfo.advance;
        }

        public float nextGlyphPosition() {
            if (this.glyphIndexInLine >= this.lineInternalGlyphInfoArray.size()) {
                Log.e(NvAndroidTextLayout.TAG, "LineGlyphPositioner: glyph index out of range!");
                return 0.0f;
            }
            float internalNextGlyphPosition = internalNextGlyphPosition();
            this.glyphIndexInLine++;
            return internalNextGlyphPosition;
        }
    }

    /* loaded from: classes5.dex */
    public static class StrikeOutSegment {
        int end;
        int start;

        public StrikeOutSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    /* loaded from: classes5.dex */
    public static class VerticalLayoutContext {
        public int currentGlyphCountInLine;
        public float currentLineHeight;
        public boolean firstLine;
        public float glyphTopLine;
        public float height;
        public ArrayList<LineInfo> lineInfoArray;
        public float lineRight;
        public float width;

        /* loaded from: classes5.dex */
        public static class LineInfo {
            public float lineLeft = 0.0f;
            public float lineRight = 0.0f;
        }

        private VerticalLayoutContext() {
            this.lineInfoArray = new ArrayList<>();
        }

        private float calcGlyphLineSpacingForVerticalLayout(GlyphInfo glyphInfo) {
            float max = Math.max(glyphInfo.bounding.width(), glyphInfo.paint.measureText("X") * 2.0f);
            if (((double) max) == 0.0d) {
                return (-glyphInfo.fontAscent) + glyphInfo.fontDescent;
            }
            return max;
        }

        public void moveToNextLine(ArrayList<GlyphInfo> arrayList, float f, Paint paint) {
            float f2;
            if (!arrayList.isEmpty()) {
                Iterator<GlyphInfo> it = arrayList.iterator();
                f2 = 0.0f;
                while (it.hasNext()) {
                    f2 = Math.max(f2, calcGlyphLineSpacingForVerticalLayout(it.next()));
                }
            } else {
                f2 = paint.measureText("X") * 2.0f;
            }
            float f3 = this.lineRight;
            float f4 = f3 - f2;
            float f5 = (f3 + f4) / 2.0f;
            Iterator<GlyphInfo> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                GlyphInfo next = it2.next();
                RectF rectF = next.bounding;
                float f6 = f5 - ((rectF.left + rectF.right) / 2.0f);
                PointF pointF = next.pos;
                pointF.x = f6;
                rectF.offset(f6, pointF.y);
                if (next.glyphPath != null) {
                    if (NvAndroidTextLayout.shouldWorkaroundPathOffsetIssue()) {
                        Matrix matrix = new Matrix();
                        PointF pointF2 = next.pos;
                        matrix.setTranslate(pointF2.x, pointF2.y);
                        next.glyphPath.transform(matrix);
                    } else {
                        Path path = next.glyphPath;
                        PointF pointF3 = next.pos;
                        path.offset(pointF3.x, pointF3.y);
                    }
                }
            }
            LineInfo lineInfo = new LineInfo();
            lineInfo.lineLeft = f4;
            lineInfo.lineRight = this.lineRight;
            this.lineInfoArray.add(lineInfo);
            float f7 = this.width + f2;
            this.width = f7;
            if (!this.firstLine) {
                this.width = f7 + f;
            }
            this.height = Math.max(this.height, this.currentLineHeight);
            this.lineRight = f4 - f;
            this.currentLineHeight = 0.0f;
            this.currentGlyphCountInLine = 0;
            this.glyphTopLine = 0.0f;
            this.firstLine = false;
        }
    }

    /* loaded from: classes5.dex */
    public static class VisualSpanSegment {
        int end;
        int start;

        public VisualSpanSegment(int i, int i2) {
            this.start = i;
            this.end = i2;
        }
    }

    public NvAndroidTextLayout(String str, String str2, TextPaint textPaint, float f, boolean z, float f2, int i, int i2, boolean z2, int i3, int i4, boolean z3, boolean z4, boolean z5, boolean z6, ArrayList<LayoutSpanSegment> arrayList, ArrayList<VisualSpanSegment> arrayList2, ArrayList<StrikeOutSegment> arrayList3) {
        this.m_align = TsExtractor.TS_STREAM_TYPE_AC3;
        this.m_innerAlign = 1;
        this.m_underlineWidth = 0.0f;
        this.m_hozUnderlineInterval = 0.0f;
        this.m_strikeOutWidth = 0.0f;
        this.m_defaultPaint = textPaint;
        this.m_verticalText = z3;
        this.m_underline = z4;
        this.m_strikeOut = z5;
        this.m_measureBoundingOnly = z6;
        if (str != null) {
            this.m_plainText = str;
            this.m_text = new SpannableString(str);
            this.m_align = i;
            this.m_innerAlign = i2;
            this.m_layoutSpanSegments = arrayList;
            this.m_visualSpanSegments = arrayList2;
            this.m_strikeOutSegments = arrayList3;
            this.m_fontFamilyName = str2;
            try {
                createPaintForLayoutSpanSegments();
                setupSpansToText();
                this.m_underlineWidth = textPaint.getTextSize() * 0.05f;
                this.m_hozUnderlineInterval = textPaint.measureText("X") * 0.05f;
                this.m_strikeOutWidth = textPaint.getTextSize() * 0.05f;
                initLayout(f, z, f2, z2, i3, i4);
                this.m_lineSpacing = f2;
            } catch (Exception e) {
                jnd.a(e, new StringBuilder(""), TAG);
            }
        }
    }

    private void addStrikeOutGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList) {
        boolean z;
        int i;
        boolean z2;
        ArrayList<LayoutSpanSegment> arrayList2;
        if (this.m_strikeOut || ((arrayList2 = this.m_layoutSpanSegments) != null && !arrayList2.isEmpty())) {
            finalizeStrikeOutSegmentInfo();
            AnonymousClass2 r8 = new Comparator<GlyphInfo>() { // from class: com.cdv.text.NvAndroidTextLayout.2
                public int compare(GlyphInfo glyphInfo, GlyphInfo glyphInfo2) {
                    if (!NvAndroidTextLayout.this.m_verticalText) {
                        float f = glyphInfo.pos.x;
                        float f2 = glyphInfo2.pos.x;
                        if (f < f2) {
                            return -1;
                        }
                        return f > f2 ? 1 : 0;
                    }
                    float f3 = glyphInfo.pos.y;
                    float f4 = glyphInfo2.pos.y;
                    if (f3 < f4) {
                        return -1;
                    }
                    return f3 > f4 ? 1 : 0;
                }
            };
            int size = this.m_glyphLines.size();
            for (int i2 = 0; i2 < size; i2++) {
                ArrayList<GlyphInfo> arrayList3 = this.m_glyphLines.get(i2);
                ArrayList<GlyphInfo> arrayList4 = arrayList.get(i2);
                if (!arrayList3.isEmpty()) {
                    ArrayList<GlyphInfo> arrayList5 = new ArrayList<>(arrayList3);
                    Collections.sort(arrayList5, r8);
                    int size2 = arrayList3.size();
                    int i3 = 0;
                    int i4 = -1;
                    while (i3 < size2) {
                        if (arrayList5.get(i3).strikeOut) {
                            if (i4 < 0) {
                                i4 = i3;
                                i = i4;
                                i3 = i + 1;
                            }
                            i = i3;
                            i3 = i + 1;
                        } else {
                            if (i4 >= 0) {
                                if (i2 == size - 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                i = i3;
                                emitStrikeOutGlyph(arrayList4, z2, this.m_glyphLinesBounding[i2], arrayList5, i4, i3);
                                i4 = -1;
                                i3 = i + 1;
                            }
                            i = i3;
                            i3 = i + 1;
                        }
                    }
                    if (i4 >= 0) {
                        if (i2 == size - 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        emitStrikeOutGlyph(arrayList4, z, this.m_glyphLinesBounding[i2], arrayList5, i4, size2);
                    }
                }
            }
        }
    }

    private boolean addUnderlineGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList) {
        boolean z;
        int i;
        boolean z2;
        ArrayList<LayoutSpanSegment> arrayList2;
        if (!this.m_underline && ((arrayList2 = this.m_layoutSpanSegments) == null || arrayList2.isEmpty())) {
            return false;
        }
        finalizeVisualSegmentInfo();
        AnonymousClass1 r9 = new Comparator<GlyphInfo>() { // from class: com.cdv.text.NvAndroidTextLayout.1
            public int compare(GlyphInfo glyphInfo, GlyphInfo glyphInfo2) {
                if (!NvAndroidTextLayout.this.m_verticalText) {
                    float f = glyphInfo.pos.x;
                    float f2 = glyphInfo2.pos.x;
                    if (f < f2) {
                        return -1;
                    }
                    return f > f2 ? 1 : 0;
                }
                float f3 = glyphInfo.pos.y;
                float f4 = glyphInfo2.pos.y;
                if (f3 < f4) {
                    return -1;
                }
                return f3 > f4 ? 1 : 0;
            }
        };
        int size = this.m_glyphLines.size();
        boolean z3 = false;
        for (int i2 = 0; i2 < size; i2++) {
            ArrayList<GlyphInfo> arrayList3 = this.m_glyphLines.get(i2);
            ArrayList<GlyphInfo> arrayList4 = arrayList.get(i2);
            if (!arrayList3.isEmpty()) {
                ArrayList<GlyphInfo> arrayList5 = new ArrayList<>(arrayList3);
                Collections.sort(arrayList5, r9);
                int size2 = arrayList3.size();
                int i3 = 0;
                int i4 = -1;
                while (i3 < size2) {
                    if (arrayList5.get(i3).underline) {
                        if (i4 < 0) {
                            i4 = i3;
                            i = i4;
                            i3 = i + 1;
                        }
                        i = i3;
                        i3 = i + 1;
                    } else {
                        if (i4 >= 0) {
                            if (i2 == size - 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            i = i3;
                            emitUnderlineGlyph(arrayList4, z2, this.m_glyphLinesBounding[i2], arrayList5, i4, i3);
                            i4 = -1;
                            z3 = true;
                            i3 = i + 1;
                        }
                        i = i3;
                        i3 = i + 1;
                    }
                }
                if (i4 >= 0) {
                    if (i2 == size - 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    emitUnderlineGlyph(arrayList4, z, this.m_glyphLinesBounding[i2], arrayList5, i4, size2);
                    z3 = true;
                }
            }
        }
        return z3;
    }

    /* access modifiers changed from: private */
    public void amendSpanPaint(Paint paint, int i, int i2) {
        float f;
        boolean z;
        Typeface typeface = paint.getTypeface();
        if (typeface != null) {
            if (i > 0) {
                if (i <= 500 || typeface.isBold()) {
                    z = false;
                } else {
                    z = true;
                }
                paint.setFakeBoldText(z);
            }
            if (i2 > 0) {
                if (i2 <= 0 || typeface.isItalic()) {
                    f = 0.0f;
                } else {
                    f = -0.25f;
                }
                paint.setTextSkewX(f);
            }
        }
    }

    private void appendDecorativeGlyphs(ArrayList<ArrayList<GlyphInfo>> arrayList, ArrayList<ArrayList<GlyphInfo>> arrayList2) {
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ArrayList<GlyphInfo> arrayList3 = arrayList2.get(i);
            if (!arrayList3.isEmpty()) {
                arrayList.get(i).addAll(arrayList3);
            }
        }
    }

    private float calcGlyphAdvanceForVericalLayout(GlyphInfo glyphInfo, float f, boolean z) {
        float f2 = (-glyphInfo.fontAscent) + glyphInfo.fontDescent;
        if (z && f != 0.0f) {
            return f2 + f;
        }
        if (z || f == 100.0f) {
            return f2;
        }
        return f2 * (f / 100.0f);
    }

    private void createPaintForLayoutSpanSegments() {
        ArrayList<LayoutSpanSegment> arrayList = this.m_layoutSpanSegments;
        if (arrayList != null) {
            Iterator<LayoutSpanSegment> it = arrayList.iterator();
            while (it.hasNext()) {
                LayoutSpanSegment next = it.next();
                next.paint = this.m_defaultPaint;
                if (next.fontSizeRatio != 1.0f) {
                    Paint paint = new Paint(this.m_defaultPaint);
                    next.paint = paint;
                    paint.setTextSize(this.m_defaultPaint.getTextSize() * next.fontSizeRatio);
                }
                if (next.typeface != null) {
                    if (next.paint == this.m_defaultPaint) {
                        next.paint = new Paint(this.m_defaultPaint);
                    }
                    next.paint.setTypeface(next.typeface);
                    amendSpanPaint(next.paint, next.weight, next.italic);
                }
            }
        }
    }

    private void emitStrikeOutGlyph(ArrayList<GlyphInfo> arrayList, boolean z, RectF rectF, ArrayList<GlyphInfo> arrayList2, int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        int i3 = -1;
        StrikeOutSegment strikeOutSegment = null;
        for (int i4 = i; i4 < i2; i4++) {
            if (i3 >= 0) {
                if (arrayList2.get(i4).strikeOutSegment != strikeOutSegment) {
                    arrayList3.add(Integer.valueOf(i3));
                    arrayList3.add(Integer.valueOf(i4));
                }
            }
            strikeOutSegment = arrayList2.get(i4).strikeOutSegment;
            i3 = i4;
        }
        arrayList3.add(Integer.valueOf(i3));
        arrayList3.add(Integer.valueOf(i2));
        int size2 = arrayList3.size() / 2;
        for (int i5 = 0; i5 < size2; i5++) {
            int i6 = i5 * 2;
            int intValue = ((Integer) arrayList3.get(i6)).intValue();
            int intValue2 = ((Integer) arrayList3.get(i6 + 1)).intValue();
            if (!this.m_verticalText) {
                f3 = arrayList2.get(intValue).pos.x;
                if (intValue2 < size) {
                    f4 = arrayList2.get(intValue2).pos.x;
                } else {
                    f4 = rectF.right;
                }
                f = (arrayList2.get(intValue).fontAscent / 3.0f) + arrayList2.get(intValue).pos.y;
                f2 = f - this.m_strikeOutWidth;
            } else {
                float f6 = rectF.left;
                float width = rectF.width();
                float f7 = this.m_strikeOutWidth;
                float f8 = f6 + ((width + f7) / 2.0f);
                float f9 = f8 - f7;
                f = arrayList2.get(intValue).pos.y + arrayList2.get(intValue).fontAscent;
                if (intValue2 < size) {
                    f5 = arrayList2.get(intValue2).fontAscent + arrayList2.get(intValue2).pos.y;
                } else {
                    f5 = rectF.bottom;
                }
                f2 = f5;
                f4 = f8;
                f3 = f9;
            }
            GlyphInfo glyphInfo = arrayList2.get(intValue);
            GlyphInfo glyphInfo2 = new GlyphInfo();
            glyphInfo2.decorativeGlyph = true;
            glyphInfo2.startCharIdx = glyphInfo.startCharIdx;
            glyphInfo2.pos = new PointF();
            Path path = new Path();
            glyphInfo2.glyphPath = path;
            path.moveTo(f3, f);
            glyphInfo2.glyphPath.lineTo(f4, f);
            glyphInfo2.glyphPath.lineTo(f4, f2);
            glyphInfo2.glyphPath.lineTo(f3, f2);
            glyphInfo2.glyphPath.lineTo(f3, f);
            glyphInfo2.glyphPath.close();
            RectF rectF2 = new RectF();
            glyphInfo2.bounding = rectF2;
            glyphInfo2.glyphPath.computeBounds(rectF2, true);
            glyphInfo2.paint = this.m_defaultPaint;
            glyphInfo2.visualSpanSegment = glyphInfo.visualSpanSegment;
            glyphInfo2.fontAscent = glyphInfo.fontAscent;
            glyphInfo2.fontDescent = glyphInfo.fontDescent;
            arrayList.add(glyphInfo2);
        }
    }

    private void emitUnderlineGlyph(ArrayList<GlyphInfo> arrayList, boolean z, RectF rectF, ArrayList<GlyphInfo> arrayList2, int i, int i2) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        int size = arrayList2.size();
        ArrayList arrayList3 = new ArrayList();
        int i3 = -1;
        VisualSpanSegment visualSpanSegment = null;
        for (int i4 = i; i4 < i2; i4++) {
            if (i3 >= 0) {
                if (arrayList2.get(i4).visualSpanSegment != visualSpanSegment) {
                    arrayList3.add(Integer.valueOf(i3));
                    arrayList3.add(Integer.valueOf(i4));
                }
            }
            visualSpanSegment = arrayList2.get(i4).visualSpanSegment;
            i3 = i4;
        }
        arrayList3.add(Integer.valueOf(i3));
        arrayList3.add(Integer.valueOf(i2));
        int size2 = arrayList3.size() / 2;
        for (int i5 = 0; i5 < size2; i5++) {
            int i6 = i5 * 2;
            int intValue = ((Integer) arrayList3.get(i6)).intValue();
            int intValue2 = ((Integer) arrayList3.get(i6 + 1)).intValue();
            if (!this.m_verticalText) {
                f3 = arrayList2.get(intValue).pos.x;
                if (intValue2 < size) {
                    f4 = arrayList2.get(intValue2).pos.x;
                } else {
                    f4 = rectF.right;
                }
                f2 = rectF.bottom;
                if (!z) {
                    f2 -= this.m_lineSpacing;
                }
                f = f2 - this.m_underlineWidth;
            } else {
                float f6 = rectF.left - this.m_hozUnderlineInterval;
                float f7 = f6 - this.m_underlineWidth;
                float f8 = arrayList2.get(intValue).pos.y + arrayList2.get(intValue).fontAscent;
                if (intValue2 < size) {
                    f5 = arrayList2.get(intValue2).fontAscent + arrayList2.get(intValue2).pos.y;
                } else {
                    f5 = rectF.bottom;
                }
                f = f5;
                f4 = f6;
                f3 = f7;
                f2 = f8;
            }
            GlyphInfo glyphInfo = arrayList2.get(intValue);
            GlyphInfo glyphInfo2 = new GlyphInfo();
            glyphInfo2.decorativeGlyph = true;
            glyphInfo2.startCharIdx = glyphInfo.startCharIdx;
            glyphInfo2.pos = new PointF();
            Path path = new Path();
            glyphInfo2.glyphPath = path;
            path.moveTo(f3, f2);
            glyphInfo2.glyphPath.lineTo(f4, f2);
            glyphInfo2.glyphPath.lineTo(f4, f);
            glyphInfo2.glyphPath.lineTo(f3, f);
            glyphInfo2.glyphPath.lineTo(f3, f2);
            glyphInfo2.glyphPath.close();
            RectF rectF2 = new RectF();
            glyphInfo2.bounding = rectF2;
            glyphInfo2.glyphPath.computeBounds(rectF2, true);
            glyphInfo2.paint = this.m_defaultPaint;
            glyphInfo2.visualSpanSegment = glyphInfo.visualSpanSegment;
            glyphInfo2.fontAscent = glyphInfo.fontAscent;
            glyphInfo2.fontDescent = glyphInfo.fontDescent;
            arrayList.add(glyphInfo2);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0053, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void finalizeStrikeOutSegmentInfo() {
        /*
            r7 = this;
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$StrikeOutSegment> r0 = r7.m_strikeOutSegments
            if (r0 == 0) goto L_0x0055
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000b
            goto L_0x0055
        L_0x000b:
            java.util.ArrayList<java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$GlyphInfo>> r0 = r7.m_glyphLines
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0012:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0055
            java.lang.Object r2 = r0.next()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0022:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0053
            java.lang.Object r3 = r2.next()
            com.cdv.text.NvAndroidTextLayout$GlyphInfo r3 = (com.cdv.text.NvAndroidTextLayout.GlyphInfo) r3
        L_0x002e:
            if (r1 < 0) goto L_0x0051
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$StrikeOutSegment> r4 = r7.m_strikeOutSegments
            java.lang.Object r4 = r4.get(r1)
            com.cdv.text.NvAndroidTextLayout$StrikeOutSegment r4 = (com.cdv.text.NvAndroidTextLayout.StrikeOutSegment) r4
            int r5 = r3.startCharIdx
            int r6 = r4.start
            if (r5 < r6) goto L_0x0045
            int r6 = r4.end
            if (r5 >= r6) goto L_0x0045
            r3.strikeOutSegment = r4
            goto L_0x0051
        L_0x0045:
            int r1 = r1 + 1
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$StrikeOutSegment> r4 = r7.m_strikeOutSegments
            int r4 = r4.size()
            if (r1 < r4) goto L_0x002e
            r1 = -1
            goto L_0x002e
        L_0x0051:
            if (r1 >= 0) goto L_0x0022
        L_0x0053:
            if (r1 >= 0) goto L_0x0012
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.finalizeStrikeOutSegmentInfo():void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0053, code lost:
        continue;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void finalizeVisualSegmentInfo() {
        /*
            r7 = this;
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$VisualSpanSegment> r0 = r7.m_visualSpanSegments
            if (r0 == 0) goto L_0x0055
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L_0x000b
            goto L_0x0055
        L_0x000b:
            java.util.ArrayList<java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$GlyphInfo>> r0 = r7.m_glyphLines
            java.util.Iterator r0 = r0.iterator()
            r1 = 0
        L_0x0012:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L_0x0055
            java.lang.Object r2 = r0.next()
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            java.util.Iterator r2 = r2.iterator()
        L_0x0022:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L_0x0053
            java.lang.Object r3 = r2.next()
            com.cdv.text.NvAndroidTextLayout$GlyphInfo r3 = (com.cdv.text.NvAndroidTextLayout.GlyphInfo) r3
        L_0x002e:
            if (r1 < 0) goto L_0x0051
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$VisualSpanSegment> r4 = r7.m_visualSpanSegments
            java.lang.Object r4 = r4.get(r1)
            com.cdv.text.NvAndroidTextLayout$VisualSpanSegment r4 = (com.cdv.text.NvAndroidTextLayout.VisualSpanSegment) r4
            int r5 = r3.startCharIdx
            int r6 = r4.start
            if (r5 < r6) goto L_0x0045
            int r6 = r4.end
            if (r5 >= r6) goto L_0x0045
            r3.visualSpanSegment = r4
            goto L_0x0051
        L_0x0045:
            int r1 = r1 + 1
            java.util.ArrayList<com.cdv.text.NvAndroidTextLayout$VisualSpanSegment> r4 = r7.m_visualSpanSegments
            int r4 = r4.size()
            if (r1 < r4) goto L_0x002e
            r1 = -1
            goto L_0x002e
        L_0x0051:
            if (r1 >= 0) goto L_0x0022
        L_0x0053:
            if (r1 >= 0) goto L_0x0012
        L_0x0055:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.finalizeVisualSegmentInfo():void");
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x005b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void initLayout(float r9, boolean r10, float r11, boolean r12, int r13, int r14) {
        /*
            r8 = this;
            if (r12 == 0) goto L_0x0008
            boolean r0 = r8.m_verticalText
            if (r0 != 0) goto L_0x0008
            r0 = r13
            goto L_0x0016
        L_0x0008:
            android.text.SpannableString r0 = r8.m_text
            android.text.TextPaint r1 = r8.m_defaultPaint
            float r0 = android.text.Layout.getDesiredWidth(r0, r1)
            double r0 = (double) r0
            double r0 = java.lang.Math.ceil(r0)
            int r0 = (int) r0
        L_0x0016:
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            int r2 = r8.m_align
            r2 = r2 & 4
            if (r2 == 0) goto L_0x0020
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_CENTER
        L_0x0020:
            android.text.SpannableString r2 = r8.m_text
            int r3 = r2.length()
            android.text.TextPaint r4 = r8.m_defaultPaint
            r5 = 0
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r2, r5, r3, r4, r0)
            r0.setAlignment(r1)
            r1 = 1065353216(0x3f800000, float:1.0)
            r0.setLineSpacing(r11, r1)
            r0.setIncludePad(r5)
            android.text.StaticLayout r0 = r0.build()
            int r1 = r0.getHeight()
            float r1 = (float) r1
            int r2 = r8.m_align
            r3 = r2 & 64
            if (r3 == 0) goto L_0x004a
            float r2 = (float) r14
            float r2 = r2 - r1
            goto L_0x0053
        L_0x004a:
            r2 = r2 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L_0x0055
            float r2 = (float) r14
            float r2 = r2 - r1
            r1 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r1
        L_0x0053:
            r8.m_yOffset = r2
        L_0x0055:
            r8.m_layout = r0
            boolean r0 = r8.m_verticalText
            if (r0 == 0) goto L_0x0076
            r8.prepareGlyphLines()
            float r6 = (float) r13
            float r7 = (float) r14
            r1 = r8
            r2 = r12
            r3 = r9
            r4 = r10
            r5 = r11
            r1.layoutVertically(r2, r3, r4, r5, r6, r7)     // Catch: Exception -> 0x0069
            goto L_0x0076
        L_0x0069:
            r8 = move-exception
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            java.lang.String r10 = ""
            r9.<init>(r10)
            java.lang.String r10 = "NvAndroidTextLayout"
            com.oplus.aiunit.vision.jnd.a(r8, r9, r10)
        L_0x0076:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.initLayout(float, boolean, float, boolean, int, int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:190:0x04d4, code lost:
        if (r6 == 4) goto L_0x04dc;
     */
    /* JADX WARNING: Removed duplicated region for block: B:149:0x0417  */
    /* JADX WARNING: Removed duplicated region for block: B:199:0x04ec  */
    /* JADX WARNING: Removed duplicated region for block: B:256:0x045f A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:267:0x0533 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void internalPrepareGlyphLines() {
        /*
        // Method dump skipped, instructions count: 1396
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.internalPrepareGlyphLines():void");
    }

    private boolean isItalicPaint(Paint paint) {
        if (paint.getTypeface() == null) {
            return false;
        }
        if (!paint.getTypeface().isItalic() && paint.getTextSkewX() == 0.0f) {
            return false;
        }
        return true;
    }

    private boolean isSuspectableColorGlyph(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (!(charAt == 8205 || charAt == 8204)) {
                if (!Character.isHighSurrogate(charAt)) {
                    if (Character.isISOControl(charAt) || Character.isSpaceChar(charAt)) {
                        return false;
                    }
                } else if (i >= i2 - 1) {
                    return false;
                } else {
                    i++;
                    char charAt2 = str.charAt(i);
                    if (!Character.isLowSurrogate(charAt2)) {
                        return false;
                    }
                    int codePoint = Character.toCodePoint(charAt, charAt2);
                    if (Character.isISOControl(codePoint) || Character.isSpaceChar(codePoint)) {
                        return false;
                    }
                }
            }
            i++;
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:60:0x0173  */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01df  */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x020d  */
    /* JADX WARNING: Removed duplicated region for block: B:76:0x0213  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void layoutVertically(boolean r17, float r18, boolean r19, float r20, float r21, float r22) {
        /*
        // Method dump skipped, instructions count: 610
        */
        throw new UnsupportedOperationException("Method not decompiled: com.cdv.text.NvAndroidTextLayout.layoutVertically(boolean, float, boolean, float, float, float):void");
    }

    private boolean mayHaveContextualForm(String str, int i, int i2) {
        while (i < i2) {
            char charAt = str.charAt(i);
            if (charAt >= 1536 && charAt <= 1791) {
                return true;
            }
            i++;
        }
        return false;
    }

    private boolean mayHaveDubiousLigature(char c) {
        boolean z;
        Character.UnicodeBlock of = Character.UnicodeBlock.of(c);
        if (of == Character.UnicodeBlock.DEVANAGARI_EXTENDED) {
            z = true;
        } else {
            z = false;
        }
        if (of == Character.UnicodeBlock.DEVANAGARI || z) {
            return true;
        }
        return false;
    }

    private void prepareGlyphLines() {
        try {
            internalPrepareGlyphLines();
            this.m_layout = null;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
        }
    }

    private void setupSpansToText() {
        ArrayList<LayoutSpanSegment> arrayList = this.m_layoutSpanSegments;
        if (arrayList != null) {
            Iterator<LayoutSpanSegment> it = arrayList.iterator();
            while (it.hasNext()) {
                LayoutSpanSegment next = it.next();
                Paint paint = next.paint;
                if (paint != this.m_defaultPaint) {
                    if (paint.getTextSize() != this.m_defaultPaint.getTextSize()) {
                        this.m_text.setSpan(new AbsoluteSizeSpan(Math.max((int) next.paint.getTextSize(), 1)), next.start, next.end, 0);
                    }
                    if (next.typeface != null) {
                        this.m_text.setSpan(new CustomTypefaceSpan(next.typeface, next.weight, next.italic), next.start, next.end, 0);
                    }
                }
            }
        }
    }

    public static boolean shouldWorkaroundPathOffsetIssue() {
        return NvAndroidEncryptStringUtil.equals(Build.MODEL.toUpperCase(), NvAndroidEncryptStringUtil.MZR16_ENCODE);
    }

    public String FontFamilyName() {
        return this.m_fontFamilyName;
    }

    public ByteBuffer createLineInfoByteBuffer() {
        int i;
        int i2;
        try {
            Iterator<ArrayList<GlyphInfo>> it = this.m_glyphLines.iterator();
            int i3 = 4;
            while (it.hasNext()) {
                i3 = i3 + 16 + 4 + (it.next().size() * 52);
            }
            ByteBuffer allocateDirect = ByteBuffer.allocateDirect(i3);
            allocateDirect.order(ByteOrder.LITTLE_ENDIAN);
            int size = this.m_glyphLines.size();
            allocateDirect.putInt(size);
            for (int i4 = 0; i4 < size; i4++) {
                RectF rectF = this.m_glyphLinesBounding[i4];
                allocateDirect.putFloat(rectF.left);
                allocateDirect.putFloat(rectF.top);
                allocateDirect.putFloat(rectF.right);
                allocateDirect.putFloat(rectF.bottom);
                ArrayList<GlyphInfo> arrayList = this.m_glyphLines.get(i4);
                allocateDirect.putInt(arrayList.size());
                Iterator<GlyphInfo> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    GlyphInfo next = it2.next();
                    allocateDirect.putFloat(next.pos.x);
                    allocateDirect.putFloat(next.pos.y);
                    allocateDirect.putFloat(next.bounding.left);
                    allocateDirect.putFloat(next.bounding.top);
                    allocateDirect.putFloat(next.bounding.right);
                    allocateDirect.putFloat(next.bounding.bottom);
                    int i5 = 1;
                    if (next.colorGlyph) {
                        i = 1;
                    } else {
                        i = 0;
                    }
                    allocateDirect.putInt(i);
                    if (next.noShape) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    allocateDirect.putInt(i2);
                    if (!next.decorativeGlyph) {
                        i5 = 0;
                    }
                    allocateDirect.putInt(i5);
                    allocateDirect.putInt(next.startCharIdx);
                    allocateDirect.putFloat(next.paint.getTextSize());
                    allocateDirect.putFloat(next.fontAscent);
                    allocateDirect.putFloat(next.fontDescent);
                }
            }
            return allocateDirect;
        } catch (Exception e) {
            jnd.a(e, new StringBuilder(""), TAG);
            return null;
        }
    }

    public RectF getBoundingRect() {
        prepareGlyphLines();
        RectF rectF = this.m_textBounding;
        if (rectF != null) {
            return rectF;
        }
        return new RectF();
    }

    public RectF getBoundingRectAtLine(int i) {
        RectF[] rectFArr;
        RectF rectF;
        prepareGlyphLines();
        if (i < 0 || (rectFArr = this.m_glyphLinesBounding) == null || i >= rectFArr.length || (rectF = rectFArr[i]) == null) {
            return new RectF();
        }
        return rectF;
    }

    public int getGlyphCountInLine(int i) {
        ArrayList<ArrayList<GlyphInfo>> arrayList;
        prepareGlyphLines();
        if (i < 0 || (arrayList = this.m_glyphLines) == null || i >= arrayList.size() || this.m_glyphLines.get(i) == null) {
            return 0;
        }
        return this.m_glyphLines.get(i).size();
    }

    public GlyphInfo getGlyphInfo(int i, int i2) {
        ArrayList<ArrayList<GlyphInfo>> arrayList;
        prepareGlyphLines();
        if (i >= 0 && (arrayList = this.m_glyphLines) != null && i < arrayList.size() && this.m_glyphLines.get(i) != null) {
            ArrayList<GlyphInfo> arrayList2 = this.m_glyphLines.get(i);
            if (i2 >= 0 && i2 < arrayList2.size()) {
                return arrayList2.get(i2);
            }
        }
        return null;
    }

    public int getLineCount() {
        prepareGlyphLines();
        ArrayList<ArrayList<GlyphInfo>> arrayList = this.m_glyphLines;
        if (arrayList != null) {
            return arrayList.size();
        }
        return 0;
    }

    public SpannableString getText() {
        return this.m_text;
    }

    public boolean prepareDrawText() {
        prepareGlyphLines();
        return true;
    }
}
