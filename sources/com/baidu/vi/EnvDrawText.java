package com.baidu.vi;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.SparseArray;

/* loaded from: classes.dex */
public class EnvDrawText {
    private static final String DEVICE_VIVOX3L = "vivo X3L";
    private static final int FONT_STYLE_BOLD = 1;
    private static final int FONT_STYLE_ITALIC = 2;
    private static final int FONT_STYLE_NORMAL = 0;
    private static Bitmap defaultFontBmp;
    public static SparseArray<a> fontCache;
    private static Context mContext;
    private static String phonetype;

    /* JADX WARNING: Removed duplicated region for block: B:117:0x0272 A[EDGE_INSN: B:117:0x0272->B:95:0x0272 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x01df A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:72:0x01f0 A[Catch: all -> 0x02d6, TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:75:0x01f5 A[Catch: all -> 0x02d6, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:78:0x01fe A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x0205 A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:82:0x0212  */
    /* JADX WARNING: Removed duplicated region for block: B:83:0x0215  */
    /* JADX WARNING: Removed duplicated region for block: B:90:0x022a A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:97:0x027a A[Catch: all -> 0x02d6, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:25:0x00d7, B:27:0x00db, B:30:0x00e4, B:32:0x00ec, B:35:0x00f1, B:36:0x00f6, B:38:0x00fa, B:39:0x0101, B:41:0x0106, B:42:0x0124, B:44:0x0138, B:45:0x0148, B:47:0x0150, B:50:0x015f, B:51:0x0164, B:53:0x016a, B:56:0x017d, B:58:0x0197, B:65:0x01db, B:67:0x01df, B:70:0x01e8, B:72:0x01f0, B:75:0x01f5, B:76:0x01fa, B:78:0x01fe, B:79:0x0205, B:80:0x0208, B:85:0x0218, B:86:0x021c, B:88:0x0222, B:90:0x022a, B:92:0x0235, B:94:0x025a, B:95:0x0272, B:97:0x027a, B:99:0x0287, B:100:0x02a7, B:102:0x02bd, B:104:0x02c2, B:106:0x02cb, B:108:0x02d1), top: B:113:0x0011 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized int[] drawText(java.lang.String r23, int r24, int r25, int[] r26, int r27, int r28, int r29, int r30, int r31) {
        /*
        // Method dump skipped, instructions count: 729
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.vi.EnvDrawText.drawText(java.lang.String, int, int, int[], int, int, int, int, int):int[]");
    }

    private static Bitmap drawTextAlpha(String str, int i, int i2, int i3) {
        int i4;
        int desiredWidth;
        Canvas canvas = new Canvas();
        TextPaint textPaint = new TextPaint();
        if (TextUtils.isEmpty(phonetype)) {
            phonetype = Build.MODEL;
        }
        String str2 = phonetype;
        int i5 = 0;
        if (str2 == null || !str2.equals(DEVICE_VIVOX3L)) {
            i4 = i2;
        } else {
            i4 = 0;
        }
        textPaint.reset();
        textPaint.setSubpixelText(false);
        textPaint.setAntiAlias(false);
        textPaint.setTextSize((float) i);
        textPaint.setTypeface(getTypeface(i4));
        float f = (((float) i3) * 1.3f) + 0.5f;
        int i6 = 92;
        int indexOf = str.indexOf(92, 0);
        Bitmap bitmap = null;
        if (indexOf == -1) {
            Paint.FontMetrics fontMetrics = textPaint.getFontMetrics();
            int desiredWidth2 = (int) (Layout.getDesiredWidth(str, 0, str.length(), textPaint) + f);
            int ceil = (int) Math.ceil((double) (fontMetrics.descent - fontMetrics.ascent));
            if (desiredWidth2 > 0 && ceil > 0) {
                bitmap = Bitmap.createBitmap(desiredWidth2, ceil, Bitmap.Config.ALPHA_8);
                if (bitmap == null) {
                    return bitmap;
                }
                bitmap.eraseColor(0);
                canvas.setBitmap(bitmap);
            }
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(str, f * 0.5f, 0.0f - fontMetrics.ascent, textPaint);
        } else {
            int i7 = indexOf + 1;
            int desiredWidth3 = (int) (((double) Layout.getDesiredWidth(str.substring(0, indexOf), textPaint)) + 0.5d);
            int i8 = 2;
            while (true) {
                int indexOf2 = str.indexOf(i6, i7);
                if (indexOf2 <= 0) {
                    break;
                }
                int desiredWidth4 = (int) (((double) Layout.getDesiredWidth(str.substring(i7, indexOf2), textPaint)) + 0.5d);
                if (desiredWidth4 > desiredWidth3) {
                    desiredWidth3 = desiredWidth4;
                }
                i7 = indexOf2 + 1;
                i8++;
                i6 = 92;
            }
            if (i7 != str.length() && (desiredWidth = (int) (((double) Layout.getDesiredWidth(str.substring(i7, str.length()), textPaint)) + 0.5d)) > desiredWidth3) {
                desiredWidth3 = desiredWidth;
            }
            Paint.FontMetrics fontMetrics2 = textPaint.getFontMetrics();
            int ceil2 = (int) Math.ceil((double) (fontMetrics2.descent - fontMetrics2.ascent));
            int i9 = desiredWidth3 + i3;
            int i10 = i8 * ceil2;
            if (i9 > 0 && i10 > 0) {
                bitmap = Bitmap.createBitmap(i9, i10, Bitmap.Config.ALPHA_8);
                if (bitmap == null) {
                    return bitmap;
                }
                bitmap.eraseColor(0);
                canvas.setBitmap(bitmap);
            }
            textPaint.setTextAlign(getTextAlignedType(3));
            float f2 = ((float) i9) - (f * 0.5f);
            int i11 = 0;
            while (true) {
                int indexOf3 = str.indexOf(92, i5);
                if (indexOf3 <= 0) {
                    break;
                }
                String substring = str.substring(i5, indexOf3);
                Layout.getDesiredWidth(substring, textPaint);
                textPaint.setStyle(Paint.Style.FILL);
                canvas.drawText(substring, f2, ((float) (i11 * ceil2)) - fontMetrics2.ascent, textPaint);
                i11++;
                i5 = indexOf3 + 1;
            }
            if (i5 != str.length()) {
                String substring2 = str.substring(i5, str.length());
                Layout.getDesiredWidth(substring2, textPaint);
                textPaint.setStyle(Paint.Style.FILL);
                canvas.drawText(substring2, f2, ((float) (i11 * ceil2)) - fontMetrics2.ascent, textPaint);
            }
        }
        return bitmap;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00dd A[Catch: all -> 0x02b1, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:26:0x00d9, B:28:0x00dd, B:31:0x00e6, B:35:0x00f0, B:36:0x00f5, B:38:0x00f9, B:39:0x0100, B:41:0x0105, B:42:0x0123, B:43:0x0135, B:44:0x0145, B:46:0x014d, B:49:0x015c, B:50:0x0161, B:52:0x0167, B:55:0x017a, B:57:0x0194, B:63:0x01d5, B:65:0x01d9, B:68:0x01e2, B:72:0x01ec, B:73:0x01f1, B:75:0x01f5, B:76:0x01fc, B:77:0x01ff, B:82:0x020f, B:83:0x0213, B:85:0x0219, B:87:0x0221, B:89:0x022c, B:91:0x0251, B:92:0x0269, B:94:0x0271, B:96:0x027e, B:97:0x029e), top: B:102:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00ee A[DONT_GENERATE] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00f0 A[Catch: all -> 0x02b1, TRY_ENTER, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:26:0x00d9, B:28:0x00dd, B:31:0x00e6, B:35:0x00f0, B:36:0x00f5, B:38:0x00f9, B:39:0x0100, B:41:0x0105, B:42:0x0123, B:43:0x0135, B:44:0x0145, B:46:0x014d, B:49:0x015c, B:50:0x0161, B:52:0x0167, B:55:0x017a, B:57:0x0194, B:63:0x01d5, B:65:0x01d9, B:68:0x01e2, B:72:0x01ec, B:73:0x01f1, B:75:0x01f5, B:76:0x01fc, B:77:0x01ff, B:82:0x020f, B:83:0x0213, B:85:0x0219, B:87:0x0221, B:89:0x022c, B:91:0x0251, B:92:0x0269, B:94:0x0271, B:96:0x027e, B:97:0x029e), top: B:102:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00f9 A[Catch: all -> 0x02b1, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:26:0x00d9, B:28:0x00dd, B:31:0x00e6, B:35:0x00f0, B:36:0x00f5, B:38:0x00f9, B:39:0x0100, B:41:0x0105, B:42:0x0123, B:43:0x0135, B:44:0x0145, B:46:0x014d, B:49:0x015c, B:50:0x0161, B:52:0x0167, B:55:0x017a, B:57:0x0194, B:63:0x01d5, B:65:0x01d9, B:68:0x01e2, B:72:0x01ec, B:73:0x01f1, B:75:0x01f5, B:76:0x01fc, B:77:0x01ff, B:82:0x020f, B:83:0x0213, B:85:0x0219, B:87:0x0221, B:89:0x022c, B:91:0x0251, B:92:0x0269, B:94:0x0271, B:96:0x027e, B:97:0x029e), top: B:102:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0100 A[Catch: all -> 0x02b1, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:26:0x00d9, B:28:0x00dd, B:31:0x00e6, B:35:0x00f0, B:36:0x00f5, B:38:0x00f9, B:39:0x0100, B:41:0x0105, B:42:0x0123, B:43:0x0135, B:44:0x0145, B:46:0x014d, B:49:0x015c, B:50:0x0161, B:52:0x0167, B:55:0x017a, B:57:0x0194, B:63:0x01d5, B:65:0x01d9, B:68:0x01e2, B:72:0x01ec, B:73:0x01f1, B:75:0x01f5, B:76:0x01fc, B:77:0x01ff, B:82:0x020f, B:83:0x0213, B:85:0x0219, B:87:0x0221, B:89:0x022c, B:91:0x0251, B:92:0x0269, B:94:0x0271, B:96:0x027e, B:97:0x029e), top: B:102:0x0011 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0105 A[Catch: all -> 0x02b1, TryCatch #0 {, blocks: (B:4:0x0011, B:6:0x0023, B:7:0x0027, B:9:0x002c, B:13:0x0039, B:15:0x0056, B:16:0x0069, B:18:0x007a, B:20:0x009e, B:26:0x00d9, B:28:0x00dd, B:31:0x00e6, B:35:0x00f0, B:36:0x00f5, B:38:0x00f9, B:39:0x0100, B:41:0x0105, B:42:0x0123, B:43:0x0135, B:44:0x0145, B:46:0x014d, B:49:0x015c, B:50:0x0161, B:52:0x0167, B:55:0x017a, B:57:0x0194, B:63:0x01d5, B:65:0x01d9, B:68:0x01e2, B:72:0x01ec, B:73:0x01f1, B:75:0x01f5, B:76:0x01fc, B:77:0x01ff, B:82:0x020f, B:83:0x0213, B:85:0x0219, B:87:0x0221, B:89:0x022c, B:91:0x0251, B:92:0x0269, B:94:0x0271, B:96:0x027e, B:97:0x029e), top: B:102:0x0011 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static synchronized android.graphics.Bitmap drawTextExt(java.lang.String r23, int r24, int r25, int[] r26, int r27, int r28, int r29, int r30, int r31) {
        /*
        // Method dump skipped, instructions count: 692
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.vi.EnvDrawText.drawTextExt(java.lang.String, int, int, int[], int, int, int, int, int):android.graphics.Bitmap");
    }

    private static Paint.Align getTextAlignedType(int i) {
        if (1 == i) {
            return Paint.Align.LEFT;
        }
        if (2 == i) {
            return Paint.Align.RIGHT;
        }
        return Paint.Align.CENTER;
    }

    private static Bitmap getTextBitmap() {
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(false);
        paint.setTextSize(12.0f);
        paint.setTypeface(Typeface.DEFAULT);
        float measureText = paint.measureText("!");
        float descent = paint.descent() - paint.ascent();
        if (measureText <= 0.0f) {
            measureText = 3.0f;
        }
        if (descent <= 0.0f) {
            descent = 15.0f;
        }
        Bitmap createBitmap = Bitmap.createBitmap((int) Math.ceil((double) measureText), (int) Math.ceil((double) descent), Bitmap.Config.ALPHA_8);
        createBitmap.eraseColor(0);
        Canvas canvas = new Canvas();
        canvas.setBitmap(createBitmap);
        canvas.drawText("!", 0.0f, 0.0f - paint.ascent(), paint);
        return createBitmap;
    }

    private static short[] getTextSize(String str, int i, int i2) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize((float) i);
        textPaint.setTypeface(getTypeface(i2));
        short[] sArr = new short[length];
        int i3 = 0;
        while (i3 < length) {
            int i4 = i3 + 1;
            sArr[i3] = (short) ((int) (((double) Layout.getDesiredWidth(str, 0, i4, textPaint)) + 0.5d));
            i3 = i4;
        }
        return sArr;
    }

    private static float[] getTextSizeExt(String str, int i, int i2) {
        if (str.length() == 0) {
            return null;
        }
        Paint paint = new Paint();
        paint.setSubpixelText(true);
        paint.setAntiAlias(true);
        paint.setTextSize((float) i);
        paint.setTypeface(getTypeface(i2));
        return new float[]{paint.measureText(str), paint.descent() - paint.ascent()};
    }

    private static short[] getTextSizeWithHalo(String str, int i, int i2, int i3) {
        int length = str.length();
        if (length == 0) {
            return null;
        }
        TextPaint textPaint = new TextPaint();
        textPaint.setSubpixelText(true);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize((float) i);
        textPaint.setTypeface(getTypeface(i2));
        if (i3 != 0) {
            textPaint.setStrokeWidth((float) i3);
            textPaint.setStrokeCap(Paint.Cap.ROUND);
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStyle(Paint.Style.STROKE);
        }
        short[] sArr = new short[length];
        int i4 = 0;
        while (i4 < length) {
            int i5 = i4 + 1;
            sArr[i4] = (short) ((int) (((double) Layout.getDesiredWidth(str, 0, i5, textPaint)) + 0.5d));
            i4 = i5;
        }
        return sArr;
    }

    private static Typeface getTypeface(int i) {
        Typeface typeface = Typeface.DEFAULT;
        if (i == 1) {
            return Typeface.DEFAULT_BOLD;
        }
        if (i != 2) {
            return typeface;
        }
        return Typeface.create(typeface, 2);
    }

    private static synchronized boolean isSystemFontChanged() {
        synchronized (EnvDrawText.class) {
            if (defaultFontBmp == null) {
                defaultFontBmp = getTextBitmap();
                return false;
            }
            Bitmap textBitmap = getTextBitmap();
            if (!nativeIsBitmapSame(textBitmap, defaultFontBmp)) {
                defaultFontBmp.recycle();
                defaultFontBmp = Bitmap.createBitmap(textBitmap);
                textBitmap.recycle();
                return true;
            }
            textBitmap.recycle();
            return false;
        }
    }

    private static native boolean nativeIsBitmapSame(Bitmap bitmap, Bitmap bitmap2);

    public static synchronized void registFontCache(int i, Typeface typeface) {
        synchronized (EnvDrawText.class) {
            if (i != 0 && typeface != null) {
                if (fontCache == null) {
                    fontCache = new SparseArray<>();
                }
                a aVar = fontCache.get(i);
                if (aVar == null) {
                    a aVar2 = new a();
                    aVar2.f1229a = typeface;
                    aVar2.b++;
                    fontCache.put(i, aVar2);
                } else {
                    aVar.b++;
                }
            }
        }
    }

    public static synchronized void removeFontCache(int i) {
        synchronized (EnvDrawText.class) {
            a aVar = fontCache.get(i);
            if (aVar != null) {
                int i2 = aVar.b - 1;
                aVar.b = i2;
                if (i2 == 0) {
                    fontCache.remove(i);
                }
            }
        }
    }

    public static void setContext(Context context) {
        mContext = context;
    }
}
