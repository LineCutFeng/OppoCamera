package androidx.graphics.opengl.egl;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntProgression;
import kotlin.ranges.RangesKt;

/* compiled from: EGLConfigAttributes.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0015\n\u0002\b\t\u0018\u0000 \u000b2\u00020\u0001:\u0002\n\u000bB\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\t\u001a\u00020\u0003R\u001c\u0010\u0002\u001a\u00020\u00038\u0000X\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\f"}, d2 = {"Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "", "attrs", "", "([I)V", "getAttrs$annotations", "()V", "getAttrs", "()[I", "toArray", "Builder", "Companion", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEGLConfigAttributes.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributes\n+ 2 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,244:1\n47#2:245\n47#2:247\n47#2:249\n1#3:246\n1#3:248\n1#3:250\n*S KotlinDebug\n*F\n+ 1 EGLConfigAttributes.kt\nandroidx/graphics/opengl/egl/EGLConfigAttributes\n*L\n198#1:245\n215#1:247\n231#1:249\n198#1:246\n215#1:248\n231#1:250\n*E\n"})
/* loaded from: classes.dex */
public final class EGLConfigAttributes {
    public static final Companion Companion = new Companion(null);
    public static final int EGL_COLOR_COMPONENT_TYPE_EXT = 13113;
    public static final int EGL_COLOR_COMPONENT_TYPE_FIXED_EXT = 13114;
    public static final int EGL_COLOR_COMPONENT_TYPE_FLOAT_EXT = 13115;
    @JvmField
    public static final EGLConfigAttributes RGBA_1010102;
    @JvmField
    public static final EGLConfigAttributes RGBA_8888;
    @JvmField
    public static final EGLConfigAttributes RGBA_F16;
    private final int[] attrs;

    /* compiled from: EGLConfigAttributes.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bJ\u0016\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005J\u0015\u0010\u000f\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0005H\u0004R*\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005`\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Landroidx/graphics/opengl/egl/EGLConfigAttributes$Builder;", "", "()V", "attrs", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "build", "Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "include", "", "attributes", "setAttribute", "attribute", "value", TypedValues.TransitionType.S_TO, "that", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Builder {
        private final HashMap<Integer, Integer> attrs = new HashMap<>();

        public final EGLConfigAttributes build() {
            Set<Map.Entry<Integer, Integer>> entrySet = this.attrs.entrySet();
            Intrinsics.checkNotNullExpressionValue(entrySet, "attrs.entries");
            int[] iArr = new int[(entrySet.size() * 2) + 1];
            int i = 0;
            for (Map.Entry<Integer, Integer> entry : entrySet) {
                Integer key = entry.getKey();
                Intrinsics.checkNotNullExpressionValue(key, "entry.key");
                iArr[i] = key.intValue();
                Integer value = entry.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "entry.value");
                iArr[i + 1] = value.intValue();
                i += 2;
            }
            iArr[i] = 12344;
            return new EGLConfigAttributes(iArr);
        }

        public final void include(EGLConfigAttributes eGLConfigAttributes) {
            Intrinsics.checkNotNullParameter(eGLConfigAttributes, "attributes");
            int[] attrs = eGLConfigAttributes.getAttrs();
            IntProgression step = RangesKt.step(RangesKt.until(0, attrs.length - 1), 2);
            int first = step.getFirst();
            int last = step.getLast();
            int step2 = step.getStep();
            if ((step2 > 0 && first <= last) || (step2 < 0 && last <= first)) {
                while (true) {
                    this.attrs.put(Integer.valueOf(attrs[first]), Integer.valueOf(attrs[first + 1]));
                    if (first != last) {
                        first += step2;
                    } else {
                        return;
                    }
                }
            }
        }

        /* renamed from: setAttribute */
        public final Builder to(int i, int i2) {
            this.attrs.put(Integer.valueOf(i), Integer.valueOf(i2));
            return this;
        }
    }

    /* compiled from: EGLConfigAttributes.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u00020\b8\u0006X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\b8\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Landroidx/graphics/opengl/egl/EGLConfigAttributes$Companion;", "", "()V", "EGL_COLOR_COMPONENT_TYPE_EXT", "", "EGL_COLOR_COMPONENT_TYPE_FIXED_EXT", "EGL_COLOR_COMPONENT_TYPE_FLOAT_EXT", "RGBA_1010102", "Landroidx/graphics/opengl/egl/EGLConfigAttributes;", "RGBA_8888", "RGBA_F16", "graphics-core_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        Builder builder = new Builder();
        builder.to(12352, 4);
        builder.to(12324, 8);
        builder.to(12323, 8);
        builder.to(12322, 8);
        builder.to(12321, 8);
        builder.to(12325, 0);
        builder.to(12327, 12344);
        builder.to(12326, 0);
        builder.to(12339, 4);
        RGBA_8888 = builder.build();
        Builder builder2 = new Builder();
        builder2.to(12352, 4);
        builder2.to(12324, 10);
        builder2.to(12323, 10);
        builder2.to(12322, 10);
        builder2.to(12321, 2);
        builder2.to(12325, 0);
        builder2.to(12326, 0);
        builder2.to(12339, 4);
        RGBA_1010102 = builder2.build();
        Builder builder3 = new Builder();
        builder3.to(12352, 4);
        builder3.to(EGL_COLOR_COMPONENT_TYPE_EXT, EGL_COLOR_COMPONENT_TYPE_FLOAT_EXT);
        builder3.to(12324, 16);
        builder3.to(12323, 16);
        builder3.to(12322, 16);
        builder3.to(12321, 16);
        builder3.to(12325, 0);
        builder3.to(12326, 0);
        builder3.to(12339, 4);
        RGBA_F16 = builder3.build();
    }

    public EGLConfigAttributes(int[] iArr) {
        Intrinsics.checkNotNullParameter(iArr, "attrs");
        this.attrs = iArr;
    }

    public final int[] getAttrs() {
        return this.attrs;
    }

    public final int[] toArray() {
        return (int[]) this.attrs.clone();
    }

    @PublishedApi
    public static /* synthetic */ void getAttrs$annotations() {
    }
}
