package com.oplus.aiunit.vision;

import com.oplus.vfxsdk.common.UniformType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ChannelData.kt */
@SourceDebugExtension({"SMAP\nChannelData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChannelData.kt\ncom/oplus/vfxsdk/common/ChannelData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,100:1\n1549#2:101\n1620#2,2:102\n1622#2:105\n1208#2,2:106\n1238#2,4:108\n1#3:104\n11065#4:112\n11400#4,3:113\n37#5,2:116\n*S KotlinDebug\n*F\n+ 1 ChannelData.kt\ncom/oplus/vfxsdk/common/ChannelData\n*L\n94#1:101\n94#1:102,2\n94#1:105\n95#1:106,2\n95#1:108,4\n96#1:112\n96#1:113,3\n96#1:116,2\n*E\n"})
/* loaded from: classes4.dex */
public final class v93 {

    /* renamed from: a  reason: collision with root package name */
    public String f11148a = "";
    public UniformType b = UniformType.Float;
    public Object c;
    public boolean d;
    public zoa e;

    /* compiled from: ChannelData.kt */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f11149a;

        static {
            int[] iArr = new int[UniformType.values().length];
            try {
                iArr[UniformType.Float.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UniformType.Range.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UniformType.Int.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UniformType.Vec2.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UniformType.Vec3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[UniformType.Vec4.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[UniformType.Color.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f11149a = iArr;
        }
    }

    public final void a(int i, Object obj) {
        Intrinsics.checkNotNullParameter(obj, "value");
        switch (a.f11149a[this.b.ordinal()]) {
            case 1:
            case 2:
                this.c = (Float) obj;
                break;
            case 3:
                this.c = Integer.valueOf(Math.round(((Float) obj).floatValue()));
                break;
            case 4:
                if (this.c == null) {
                    this.c = new float[2];
                }
                Object obj2 = this.c;
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj2)[i] = ((Float) obj).floatValue();
                break;
            case 5:
                if (this.c == null) {
                    this.c = new float[3];
                }
                Object obj3 = this.c;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj3)[i] = ((Float) obj).floatValue();
                break;
            case 6:
            case 7:
                if (this.c == null) {
                    this.c = new float[4];
                }
                Object obj4 = this.c;
                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.FloatArray");
                ((float[]) obj4)[i] = ((Float) obj).floatValue();
                break;
            default:
                this.c = obj;
                break;
        }
        zoa zoa = this.e;
        if (zoa != null) {
            String str = this.f11148a;
            Object obj5 = this.c;
            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Any");
            zoa.a(obj5, str);
        }
    }

    public final Object b(int i) {
        float f;
        switch (a.f11149a[this.b.ordinal()]) {
            case 1:
            case 2:
                Object obj = this.c;
                if (obj instanceof Float) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
                    f = ((Float) obj).floatValue();
                } else if (obj instanceof Number) {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                    f = ((Number) obj).floatValue();
                } else {
                    f = 0.0f;
                }
                return Float.valueOf(f);
            case 3:
                Object obj2 = this.c;
                if (!(obj2 instanceof Integer)) {
                    return 0;
                }
                Intrinsics.checkNotNull(obj2);
                return obj2;
            case 4:
            case 5:
            case 6:
            case 7:
                Object obj3 = this.c;
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.FloatArray");
                return Float.valueOf(((float[]) obj3)[i]);
            default:
                return new Object();
        }
    }

    public final void c(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "values");
        this.c = obj;
    }
}
