package com.oplus.gallery.photopager.animationcontrol.scrollerimpl;

import com.oplus.aiunit.vision.ygc;
import com.oplus.channel.client.utils.Constants;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ProjectionBoundBox.kt */
@SourceDebugExtension({"SMAP\nProjectionBoundBox.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ProjectionBoundBox.kt\ncom/oplus/gallery/photopager/animationcontrol/scrollerimpl/BoundingBox\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,551:1\n1#2:552\n13579#3,2:553\n*S KotlinDebug\n*F\n+ 1 ProjectionBoundBox.kt\ncom/oplus/gallery/photopager/animationcontrol/scrollerimpl/BoundingBox\n*L\n320#1:553,2\n*E\n"})
/* loaded from: classes10.dex */
public class BoundingBox {

    /* renamed from: a  reason: collision with root package name */
    public boolean f15188a = true;
    public final float[] b;
    public final float[] c;
    public float d;
    public float e;
    public float f;
    public float g;

    /* compiled from: ProjectionBoundBox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, d2 = {"Lcom/oplus/gallery/photopager/animationcontrol/scrollerimpl/BoundingBox$Axis;", "", "indicator", "", "(Ljava/lang/String;II)V", "getIndicator", "()I", "X", "Y", "Z", "photopager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public enum Axis {
        X(0),
        Y(1),
        Z(2);
        
        private final int indicator;

        Axis(int i) {
            this.indicator = i;
        }

        public final int getIndicator() {
            return this.indicator;
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/oplus/gallery/photopager/animationcontrol/scrollerimpl/BoundingBox$Boundary;", "", "indicator", "", "(Ljava/lang/String;II)V", "getIndicator", "()I", "LEFT", "RIGHT", "FRONT", "BACK", "TOP", "BOTTOM", "photopager_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes10.dex */
    public enum Boundary {
        LEFT(0),
        RIGHT(1),
        FRONT(0),
        BACK(1),
        TOP(0),
        BOTTOM(1);
        
        private final int indicator;

        Boundary(int i) {
            this.indicator = i;
        }

        public final int getIndicator() {
            return this.indicator;
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f15189a;

        static {
            int[] iArr = new int[Boundary.values().length];
            try {
                iArr[Boundary.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Boundary.RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Boundary.TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Boundary.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Boundary.FRONT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[Boundary.BACK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f15189a = iArr;
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $left;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$left = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$left;
            floatRef.element = Math.min(floatRef.element, this.this$0.b[i]);
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class c extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $right;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public c(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$right = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$right;
            floatRef.element = Math.max(floatRef.element, this.this$0.b[i]);
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class d extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $top;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public d(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$top = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$top;
            floatRef.element = Math.min(floatRef.element, this.this$0.b[i]);
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class e extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $bottom;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public e(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$bottom = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$bottom;
            floatRef.element = Math.max(floatRef.element, this.this$0.b[i]);
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class f extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $back;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public f(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$back = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$back;
            floatRef.element = Math.min(floatRef.element, this.this$0.b[i]);
        }
    }

    /* compiled from: ProjectionBoundBox.kt */
    /* loaded from: classes10.dex */
    public static final class g extends Lambda implements Function1<Integer, Unit> {
        final /* synthetic */ Ref.FloatRef $front;
        final /* synthetic */ BoundingBox this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public g(Ref.FloatRef floatRef, BoundingBox boundingBox) {
            super(1);
            this.$front = floatRef;
            this.this$0 = boundingBox;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.INSTANCE;
        }

        public final void invoke(int i) {
            Ref.FloatRef floatRef = this.$front;
            floatRef.element = Math.max(floatRef.element, this.this$0.b[i]);
        }
    }

    public BoundingBox() {
        float[] fArr = new float[24];
        for (int i = 0; i < 24; i++) {
            fArr[i] = 0.0f;
        }
        this.b = fArr;
        float[] fArr2 = new float[24];
        for (int i2 = 0; i2 < 24; i2++) {
            fArr2[i2] = 0.0f;
        }
        this.c = fArr2;
        this.d = Float.POSITIVE_INFINITY;
        this.e = Float.NEGATIVE_INFINITY;
        this.f = Float.POSITIVE_INFINITY;
        this.g = Float.NEGATIVE_INFINITY;
    }

    public static void a(BoundingBox boundingBox, BoundingBox boundingBox2) {
        Intrinsics.checkNotNullParameter(boundingBox, "<this>");
        Intrinsics.checkNotNullParameter(boundingBox2, "boundingBox");
        ArraysKt___ArraysJvmKt.copyInto$default(boundingBox2.c, boundingBox.c, 0, 0, 0, 14, (Object) null);
        ArraysKt___ArraysJvmKt.copyInto$default(boundingBox2.b, boundingBox.b, 0, 0, 0, 14, (Object) null);
        boundingBox.f15188a = true;
    }

    public static int b(Boundary boundary, Boundary boundary2, Boundary boundary3, Axis axis) {
        Intrinsics.checkNotNullParameter(boundary, "horizontal");
        Intrinsics.checkNotNullParameter(boundary2, "vertical");
        Intrinsics.checkNotNullParameter(boundary3, "depth");
        Intrinsics.checkNotNullParameter(axis, "element");
        Intrinsics.checkNotNullParameter(boundary, "horizontal");
        Intrinsics.checkNotNullParameter(boundary2, "vertical");
        Intrinsics.checkNotNullParameter(boundary3, "depth");
        if (boundary != Boundary.LEFT && boundary != Boundary.RIGHT) {
            throw new IllegalArgumentException("xAxis must be either LEFT or RIGHT");
        } else if (boundary2 != Boundary.TOP && boundary2 != Boundary.BOTTOM) {
            throw new IllegalArgumentException("yAxis must be either TOP or BOTTOM");
        } else if (boundary3 == Boundary.FRONT || boundary3 == Boundary.BACK) {
            int indicator = (boundary3.getIndicator() * 4) + (boundary2.getIndicator() * 2) + boundary.getIndicator();
            if (axis == Axis.X || axis == Axis.Y || axis == Axis.Z) {
                return axis.getIndicator() + (indicator * 3);
            }
            throw new IllegalArgumentException("element must be one of X, Y, Z");
        } else {
            throw new IllegalArgumentException("zAxis must be either FRONT or BACK");
        }
    }

    public static Boundary c(int i) {
        Boundary boundary = Boundary.FRONT;
        if (i != boundary.getIndicator()) {
            boundary = Boundary.BACK;
            if (i != boundary.getIndicator()) {
                throw new IllegalArgumentException("Horizontal boundary only can be one of FRONT and BACK");
            }
        }
        return boundary;
    }

    public static Boundary d(int i) {
        Boundary boundary = Boundary.LEFT;
        if (i != boundary.getIndicator()) {
            boundary = Boundary.RIGHT;
            if (i != boundary.getIndicator()) {
                throw new IllegalArgumentException("Horizontal boundary only can be one of LEFT and RIGTH");
            }
        }
        return boundary;
    }

    public static Boundary e(int i) {
        Boundary boundary = Boundary.TOP;
        if (i != boundary.getIndicator()) {
            boundary = Boundary.BOTTOM;
            if (i != boundary.getIndicator()) {
                throw new IllegalArgumentException("Vertical boundary only can be one of TOP and BOTTOM");
            }
        }
        return boundary;
    }

    public static void f(Boundary boundary, Function1 function1) {
        Axis axis;
        Boundary boundary2;
        Boundary boundary3;
        Boundary boundary4;
        Intrinsics.checkNotNullParameter(boundary, "boundary");
        Intrinsics.checkNotNullParameter(function1, Constants.METHOD_CALLBACK);
        switch (a.f15189a[boundary.ordinal()]) {
            case 1:
            case 2:
                axis = Axis.X;
                break;
            case 3:
            case 4:
                axis = Axis.Y;
                break;
            case 5:
            case 6:
                axis = Axis.Z;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        int indicator = Boundary.LEFT.getIndicator();
        int indicator2 = Boundary.RIGHT.getIndicator();
        if (indicator <= indicator2) {
            while (true) {
                int indicator3 = Boundary.TOP.getIndicator();
                int indicator4 = Boundary.BOTTOM.getIndicator();
                if (indicator3 <= indicator4) {
                    while (true) {
                        int indicator5 = Boundary.FRONT.getIndicator();
                        int indicator6 = Boundary.BACK.getIndicator();
                        if (indicator5 <= indicator6) {
                            while (true) {
                                int[] iArr = a.f15189a;
                                int i = iArr[boundary.ordinal()];
                                if (i == 1 || i == 2) {
                                    boundary2 = boundary;
                                } else {
                                    boundary2 = d(indicator);
                                }
                                int i2 = iArr[boundary.ordinal()];
                                if (i2 == 3 || i2 == 4) {
                                    boundary3 = boundary;
                                } else {
                                    boundary3 = e(indicator3);
                                }
                                int i3 = iArr[boundary.ordinal()];
                                if (i3 == 5 || i3 == 6) {
                                    boundary4 = boundary;
                                } else {
                                    boundary4 = c(indicator5);
                                }
                                function1.invoke(Integer.valueOf(b(boundary2, boundary3, boundary4, axis)));
                                if (indicator5 != indicator6) {
                                    indicator5++;
                                }
                            }
                        }
                        if (indicator3 != indicator4) {
                            indicator3++;
                        }
                    }
                }
                if (indicator != indicator2) {
                    indicator++;
                } else {
                    return;
                }
            }
        }
    }

    public final float g() {
        m();
        Unit unit = Unit.INSTANCE;
        return this.g;
    }

    public final float h() {
        m();
        Unit unit = Unit.INSTANCE;
        return this.d;
    }

    public final float i() {
        m();
        Unit unit = Unit.INSTANCE;
        return this.e;
    }

    public final float j() {
        m();
        Unit unit = Unit.INSTANCE;
        return this.f;
    }

    public void k(float f2, float f3) {
        int indicator = Boundary.TOP.getIndicator();
        int indicator2 = Boundary.BOTTOM.getIndicator();
        float[] fArr = this.c;
        if (indicator <= indicator2) {
            while (true) {
                int indicator3 = Boundary.FRONT.getIndicator();
                int indicator4 = Boundary.BACK.getIndicator();
                if (indicator3 <= indicator4) {
                    while (true) {
                        fArr[b(Boundary.RIGHT, e(indicator), c(indicator3), Axis.X)] = f2;
                        if (indicator3 == indicator4) {
                            break;
                        }
                        indicator3++;
                    }
                }
                if (indicator == indicator2) {
                    break;
                }
                indicator++;
            }
        }
        int indicator5 = Boundary.LEFT.getIndicator();
        int indicator6 = Boundary.RIGHT.getIndicator();
        if (indicator5 <= indicator6) {
            while (true) {
                int indicator7 = Boundary.FRONT.getIndicator();
                int indicator8 = Boundary.BACK.getIndicator();
                if (indicator7 <= indicator8) {
                    while (true) {
                        fArr[b(d(indicator5), Boundary.BOTTOM, c(indicator7), Axis.Y)] = f3;
                        if (indicator7 == indicator8) {
                            break;
                        }
                        indicator7++;
                    }
                }
                if (indicator5 == indicator6) {
                    break;
                }
                indicator5++;
            }
        }
        int indicator9 = Boundary.LEFT.getIndicator();
        int indicator10 = Boundary.RIGHT.getIndicator();
        if (indicator9 <= indicator10) {
            while (true) {
                int indicator11 = Boundary.TOP.getIndicator();
                int indicator12 = Boundary.BOTTOM.getIndicator();
                if (indicator11 <= indicator12) {
                    while (true) {
                        fArr[b(d(indicator9), e(indicator11), Boundary.BACK, Axis.Z)] = 0.0f;
                        if (indicator11 == indicator12) {
                            break;
                        }
                        indicator11++;
                    }
                }
                if (indicator9 == indicator10) {
                    break;
                }
                indicator9++;
            }
        }
        this.f15188a = true;
    }

    public void l(ygc ygc) {
        Intrinsics.checkNotNullParameter(ygc, "matrix");
        float[] fArr = this.c;
        float[] fArr2 = this.b;
        ArraysKt___ArraysJvmKt.copyInto$default(fArr, fArr2, 0, 0, 0, 14, (Object) null);
        ygc.getClass();
        if (fArr2 != null) {
            if (fArr2.length % 3 == 0) {
                ygc.a(fArr2, fArr2, fArr2.length, 3);
            } else {
                throw new IllegalArgumentException("Points size must be the times of 3");
            }
        }
        this.f15188a = true;
    }

    public final void m() {
        if (this.f15188a) {
            Ref.FloatRef floatRef = new Ref.FloatRef();
            floatRef.element = Float.POSITIVE_INFINITY;
            f(Boundary.LEFT, new b(floatRef, this));
            Ref.FloatRef floatRef2 = new Ref.FloatRef();
            floatRef2.element = Float.NEGATIVE_INFINITY;
            f(Boundary.RIGHT, new c(floatRef2, this));
            Ref.FloatRef floatRef3 = new Ref.FloatRef();
            floatRef3.element = Float.POSITIVE_INFINITY;
            f(Boundary.TOP, new d(floatRef3, this));
            Ref.FloatRef floatRef4 = new Ref.FloatRef();
            floatRef4.element = Float.NEGATIVE_INFINITY;
            f(Boundary.BOTTOM, new e(floatRef4, this));
            Ref.FloatRef floatRef5 = new Ref.FloatRef();
            floatRef5.element = Float.POSITIVE_INFINITY;
            f(Boundary.BACK, new f(floatRef5, this));
            Ref.FloatRef floatRef6 = new Ref.FloatRef();
            floatRef6.element = Float.NEGATIVE_INFINITY;
            f(Boundary.FRONT, new g(floatRef6, this));
            this.d = floatRef.element;
            this.e = floatRef2.element;
            this.f = floatRef3.element;
            this.g = floatRef4.element;
            this.f15188a = false;
        }
    }
}
