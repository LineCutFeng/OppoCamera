package com.oua.util;

import android.graphics.Point;
import android.graphics.Rect;
import android.util.Size;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.l73;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public abstract class Transform {
    public static final int ROTATE_180 = 180;
    public static final int ROTATE_90_CLOCKWISE = 90;
    public static final int ROTATE_90_COUNTERCLOCKWISE = -90;
    public static final int ROTATE_NON = 0;
    private static final String TAG = "com.oua.util.Transform";

    /* loaded from: classes4.dex */
    public enum PaddingOption {
        PadBottomLeft,
        PadBottomRight,
        Central,
        NoPadding
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes4.dex */
    public @interface RotateDegree {
    }

    /* loaded from: classes4.dex */
    public static class TransformCrop extends TransformPaddingOrCrop {
        public TransformCrop(Size size, Rect rect) {
            super(size, rect, new Size(rect.width(), rect.height()), new Point(-rect.left, -rect.top));
        }

        @Override // com.oua.util.Transform
        public Rect calcValidRect() {
            return transform(this.srcRect);
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformGroup extends Transform {
        public List<Transform> transforms = new ArrayList();

        public int calcRotation() {
            int i = 0;
            for (Transform transform : this.transforms) {
                if (transform instanceof TransformRotate) {
                    i += ((TransformRotate) transform).degree;
                }
            }
            return TransformRotate.normalizeDegree(i);
        }

        @Override // com.oua.util.Transform
        public Rect calcValidRect() {
            if (this.transforms.isEmpty()) {
                return new Rect(0, 0, 0, 0);
            }
            return ((Transform) l73.a(this.transforms, -1)).calcValidRect();
        }

        @Override // com.oua.util.Transform
        public Size getDstSize() {
            if (this.transforms.isEmpty()) {
                return new Size(0, 0);
            }
            return ((Transform) l73.a(this.transforms, -1)).getDstSize();
        }

        @Override // com.oua.util.Transform
        public Size getSrcSize() {
            if (this.transforms.isEmpty()) {
                return new Size(0, 0);
            }
            return this.transforms.get(0).getSrcSize();
        }

        @Override // com.oua.util.Transform
        public double[] reverseTransform(double d, double d2) {
            return Transform.reverseTransform(this.transforms, d, d2);
        }

        @Override // com.oua.util.Transform
        public double[] transform(double d, double d2) {
            return Transform.transform(this.transforms, d, d2);
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformPadding extends TransformPaddingOrCrop {
        public TransformPadding(Size size, Size size2, int i, int i2) {
            super(size, new Rect(0, 0, size.getWidth(), size.getHeight()), size2, new Point(i, i2));
        }

        public static TransformPadding create(Size size, Size size2, PaddingOption paddingOption) {
            int i;
            int i2;
            int i3 = a.$SwitchMap$com$oua$util$Transform$PaddingOption[paddingOption.ordinal()];
            if (i3 != 1) {
                i2 = 0;
                if (i3 != 2) {
                    i = 0;
                } else {
                    i2 = size2.getWidth() - size.getWidth();
                    i = 0;
                }
            } else {
                i2 = (size2.getWidth() - size.getWidth()) / 2;
                i = (size2.getHeight() - size.getHeight()) / 2;
            }
            return new TransformPadding(size, size2, i2, i);
        }

        @Override // com.oua.util.Transform
        public Rect calcValidRect() {
            return transform(this.srcRect);
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformPaddingOrCrop extends Transform {
        public Size dstSize;
        public Point offset;
        public Rect srcRect;
        public Size srcSize;

        public TransformPaddingOrCrop(Size size, Rect rect, Size size2, Point point) {
            this.srcSize = Transform.copy(size);
            this.dstSize = Transform.copy(size2);
            this.srcRect = new Rect(rect);
            this.offset = new Point(point);
        }

        @Override // com.oua.util.Transform
        public Size getDstSize() {
            return this.dstSize;
        }

        @Override // com.oua.util.Transform
        public Size getSrcSize() {
            return this.srcSize;
        }

        @Override // com.oua.util.Transform
        public double[] reverseTransform(double d, double d2) {
            Point point = this.offset;
            return new double[]{d - ((double) point.x), d2 - ((double) point.y)};
        }

        @Override // com.oua.util.Transform
        public double[] transform(double d, double d2) {
            Point point = this.offset;
            return new double[]{d + ((double) point.x), d2 + ((double) point.y)};
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformRotate extends Transform {
        public int degree;
        public Size srcSize;

        public TransformRotate(Size size, int i) {
            this.degree = 90;
            this.srcSize = Transform.copy(size);
            this.degree = i;
        }

        public static int normalizeDegree(int i) {
            if (i < 0) {
                i = -(-i);
            }
            int i2 = i % 360;
            if (i2 == 270) {
                return -90;
            }
            return i2;
        }

        public static int reverseDegree(int i) {
            if (i == -90 || i == 90) {
                return -i;
            }
            if (i != 180) {
                return 0;
            }
            return 180;
        }

        @Override // com.oua.util.Transform
        public Size getDstSize() {
            return new Size(this.srcSize.getHeight(), this.srcSize.getWidth());
        }

        @Override // com.oua.util.Transform
        public Size getSrcSize() {
            return this.srcSize;
        }

        @Override // com.oua.util.Transform
        public double[] reverseTransform(double d, double d2) {
            int i;
            int i2;
            int i3;
            int reverseDegree = reverseDegree(this.degree);
            int width = this.srcSize.getWidth();
            int height = this.srcSize.getHeight();
            int i4 = this.degree;
            if (i4 == -90 || i4 == 90) {
                i3 = -i4;
                i = width;
                i2 = height;
            } else {
                i3 = reverseDegree;
                i2 = width;
                i = height;
            }
            return transform(d, d2, i3, i2, i);
        }

        public String toString() {
            return String.format("rotate: {degre:%d,srcSize:%s}", Integer.valueOf(this.degree), this.srcSize.toString());
        }

        @Override // com.oua.util.Transform
        public double[] transform(double d, double d2) {
            return transform(d, d2, this.degree, this.srcSize.getWidth(), this.srcSize.getHeight());
        }

        private static double[] transform(double d, double d2, int i, int i2, int i3) {
            if (i == -90) {
                return new double[]{d2, ((double) i2) - d};
            }
            if (i == 90) {
                return new double[]{((double) i3) - d2, d};
            }
            if (i == 180) {
                return new double[]{((double) i2) - d, ((double) i3) - d2};
            }
            throw new RuntimeException(bic.a("Unknow rotation degree ", i));
        }
    }

    /* loaded from: classes4.dex */
    public static class TransformScale extends Transform {
        public Size dstSize;
        public double scaleX;
        public double scaleY;
        public Size srcSize;

        public TransformScale(Size size, double d) {
            this.srcSize = Transform.copy(size);
            this.dstSize = new Size((int) (((double) size.getWidth()) * d), (int) (((double) size.getHeight()) * d));
            this.scaleX = d;
            this.scaleY = d;
        }

        public static TransformScale createFixRatioScale(Size size, Size size2) {
            return new TransformScale(size, getFixRatioSize(size, size2));
        }

        public static Size getFixRatioSize(Size size, Size size2) {
            double width = ((double) size.getWidth()) / ((double) size.getHeight());
            if (width > ((double) size2.getWidth()) / ((double) size2.getHeight())) {
                return new Size(size2.getWidth(), (int) (((double) size2.getWidth()) / width));
            }
            return new Size((int) (((double) size2.getHeight()) * width), size2.getHeight());
        }

        @Override // com.oua.util.Transform
        public Size getDstSize() {
            return this.dstSize;
        }

        @Override // com.oua.util.Transform
        public Size getSrcSize() {
            return this.srcSize;
        }

        @Override // com.oua.util.Transform
        public double[] reverseTransform(double d, double d2) {
            return new double[]{d / this.scaleX, d2 / this.scaleY};
        }

        @Override // com.oua.util.Transform
        public double[] transform(double d, double d2) {
            return new double[]{d * this.scaleX, d2 * this.scaleY};
        }

        public TransformScale(Size size, Size size2) {
            this.srcSize = Transform.copy(size);
            this.dstSize = Transform.copy(size2);
            this.scaleX = ((double) size2.getWidth()) / ((double) size.getWidth());
            this.scaleY = ((double) size2.getHeight()) / ((double) size.getHeight());
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] $SwitchMap$com$oua$util$Transform$PaddingOption;

        static {
            int[] iArr = new int[PaddingOption.values().length];
            $SwitchMap$com$oua$util$Transform$PaddingOption = iArr;
            try {
                iArr[PaddingOption.Central.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$oua$util$Transform$PaddingOption[PaddingOption.PadBottomLeft.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Size copy(Size size) {
        return new Size(size.getWidth(), size.getHeight());
    }

    public static List<Transform> createResizeAndPadding(Size size, Size size2, PaddingOption paddingOption) {
        ArrayList arrayList = new ArrayList();
        TransformScale createFixRatioScale = TransformScale.createFixRatioScale(size, size2);
        arrayList.add(createFixRatioScale);
        Size dstSize = createFixRatioScale.getDstSize();
        if (paddingOption != null) {
            arrayList.add(TransformPadding.create(dstSize, size2, paddingOption));
        }
        return arrayList;
    }

    public static List<Transform> createTransforms(Size size, Rect rect, Size size2, PaddingOption paddingOption, int i) {
        TransformScale transformScale;
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        if (rect != null) {
            TransformCrop transformCrop = new TransformCrop(size, rect);
            size = transformCrop.getDstSize();
            arrayList.add(transformCrop);
        } else {
            rect = new Rect(0, 0, size.getWidth(), size.getHeight());
            arrayList.add(null);
        }
        if (size2 != null) {
            z = true;
        }
        if (size2 == null) {
            size2 = new Size(rect.width(), rect.height());
            if (i == 90 || i == -90) {
                size2 = new Size(size2.getHeight(), size2.getWidth());
            }
        }
        if (z) {
            if (paddingOption != null) {
                transformScale = TransformScale.createFixRatioScale(size, size2);
            } else {
                transformScale = new TransformScale(size, size2);
            }
            Size dstSize = transformScale.getDstSize();
            arrayList.add(transformScale);
            size = dstSize;
        } else {
            arrayList.add(null);
        }
        if (i != 0) {
            TransformRotate transformRotate = new TransformRotate(size, i);
            size = transformRotate.getDstSize();
            arrayList.add(transformRotate);
        } else {
            arrayList.add(null);
        }
        if (paddingOption == null || paddingOption == PaddingOption.NoPadding) {
            arrayList.add(null);
        } else {
            arrayList.add(TransformPadding.create(size, size2, paddingOption));
        }
        return arrayList;
    }

    public static double[] reverseTransform(List<Transform> list, double d, double d2) {
        return reverseTransform(list, new double[]{d, d2});
    }

    public Rect calcValidRect() {
        Size dstSize = getDstSize();
        return new Rect(0, 0, dstSize.getWidth(), dstSize.getHeight());
    }

    public abstract Size getDstSize();

    public abstract Size getSrcSize();

    public abstract double[] reverseTransform(double d, double d2);

    public Rect transform(Rect rect) {
        double[] transform = transform((double) rect.left, (double) rect.top);
        double[] transform2 = transform((double) rect.right, (double) rect.bottom);
        double min = Math.min(transform[0], transform2[0]);
        double max = Math.max(transform[0], transform2[0]);
        return new Rect((int) min, (int) Math.min(transform[1], transform2[1]), (int) max, (int) Math.max(transform[1], transform2[1]));
    }

    public abstract double[] transform(double d, double d2);

    public static double[] reverseTransform(List<Transform> list, double[] dArr) {
        for (int size = list.size() - 1; size >= 0; size--) {
            dArr = list.get(size).reverseTransform(dArr);
        }
        return dArr;
    }

    public static double[] transform(List<Transform> list, double d, double d2) {
        double[] dArr = {d, d2};
        for (Transform transform : list) {
            dArr = transform.transform(dArr);
        }
        return dArr;
    }

    public double[] reverseTransform(double[] dArr) {
        return reverseTransform(dArr[0], dArr[1]);
    }

    public double[] transform(double[] dArr) {
        return transform(dArr[0], dArr[1]);
    }
}
