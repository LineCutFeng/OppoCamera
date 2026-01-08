package com.oplus.anim.model.content;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.mel;
import com.oplus.aiunit.vision.qv0;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.xs4;
import com.oplus.aiunit.vision.xv0;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public final class ShapeStroke implements xs4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f13217a;
    @Nullable
    public final tv0 b;
    public final List<tv0> c;
    public final qv0 d;
    public final xv0 e;
    public final tv0 f;
    public final LineCapType g;
    public final LineJoinType h;
    public final float i;
    public final boolean j;

    /* loaded from: classes7.dex */
    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i = a.f13218a[ordinal()];
            if (i == 1) {
                return Paint.Cap.BUTT;
            }
            if (i != 2) {
                return Paint.Cap.SQUARE;
            }
            return Paint.Cap.ROUND;
        }
    }

    /* loaded from: classes7.dex */
    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i = a.b[ordinal()];
            if (i == 1) {
                return Paint.Join.BEVEL;
            }
            if (i == 2) {
                return Paint.Join.MITER;
            }
            if (i != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13218a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f13218a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13218a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13218a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public ShapeStroke(String str, @Nullable tv0 tv0, ArrayList arrayList, qv0 qv0, xv0 xv0, tv0 tv02, LineCapType lineCapType, LineJoinType lineJoinType, float f, boolean z) {
        this.f13217a = str;
        this.b = tv0;
        this.c = arrayList;
        this.d = qv0;
        this.e = xv0;
        this.f = tv02;
        this.g = lineCapType;
        this.h = lineJoinType;
        this.i = f;
        this.j = z;
    }

    @Override // com.oplus.aiunit.vision.xs4
    public final ds4 a(az6 az6, ky6 ky6, com.oplus.anim.model.layer.a aVar) {
        return new mel(az6, aVar, this);
    }
}
