package com.coui.component.responsiveui.span;

import com.coui.component.responsiveui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* compiled from: SpanUtil.kt */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/coui/component/responsiveui/span/SpanUtil;", "", "()V", "Companion", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpanUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanUtil.kt\ncom/coui/component/responsiveui/span/SpanUtil\n+ 2 Dp.kt\ncom/coui/component/responsiveui/unit/DpKt\n*L\n1#1,77:1\n57#2:78\n*S KotlinDebug\n*F\n+ 1 SpanUtil.kt\ncom/coui/component/responsiveui/span/SpanUtil\n*L\n26#1:78\n*E\n"})
/* loaded from: classes5.dex */
public final class SpanUtil {
    public static final int DEFAULT_COLUMNS_PER_SPAN = 4;
    public static final Companion Companion = new Companion(null);

    /* renamed from: a  reason: collision with root package name */
    public static final Dp f1343a = new Dp((float) 360);

    /* compiled from: SpanUtil.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J0\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\b\b\u0002\u0010\u000f\u001a\u00020\bJ(\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00042\b\b\u0002\u0010\u0014\u001a\u00020\bJ\u0016\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\bR\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bXT¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/coui/component/responsiveui/span/SpanUtil$Companion;", "", "()V", "DEFAULT_BASE_WIDTH", "Lcom/coui/component/responsiveui/unit/Dp;", "getDEFAULT_BASE_WIDTH", "()Lcom/coui/component/responsiveui/unit/Dp;", "DEFAULT_COLUMNS_PER_SPAN", "", "calculateGapBetweenSpans", "", "windowWidth", "spanCounts", "spanWidth", "margin", "minGap", "calculateSpanCount", "baseWidth", "spanCountPerBaseWidth", "layoutGridWindowWidth", "minSpanCount", "totalColumns", "columnsPerSpan", "coui-support-responsiveui_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSpanUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpanUtil.kt\ncom/coui/component/responsiveui/span/SpanUtil$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,77:1\n1#2:78\n*E\n"})
    /* loaded from: classes5.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ float calculateGapBetweenSpans$default(Companion companion, int i, int i2, int i3, int i4, int i5, int i6, Object obj) {
            if ((i6 & 16) != 0) {
                i5 = 1;
            }
            return companion.calculateGapBetweenSpans(i, i2, i3, i4, i5);
        }

        public static /* synthetic */ int calculateSpanCount$default(Companion companion, Dp dp, int i, Dp dp2, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i2 = i;
            }
            return companion.calculateSpanCount(dp, i, dp2, i2);
        }

        public final float calculateGapBetweenSpans(int i, int i2, int i3, int i4, int i5) {
            boolean z;
            boolean z2 = false;
            if (i2 > 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (i5 >= 0) {
                    z2 = true;
                }
                if (z2) {
                    return RangesKt.coerceAtLeast(((float) ((i - (i4 * 2)) - (i3 * i2))) / (((float) i2) - 1.0f), (float) i5);
                }
                throw new IllegalArgumentException("minGap must be equal or greater than 0");
            }
            throw new IllegalArgumentException("spanCounts must be greater than 1");
        }

        public final int calculateSpanCount(int i, int i2) {
            boolean z = true;
            if (i > 0) {
                if (i2 > 0) {
                    if (i2 > i) {
                        z = false;
                    }
                    if (z) {
                        return i / i2;
                    }
                    throw new IllegalArgumentException("totalColumns must be equal or greater than columnsPerSpan".toString());
                }
                throw new IllegalArgumentException("columnsPerSpan must be positive".toString());
            }
            throw new IllegalArgumentException("totalColumns must be positive".toString());
        }

        public final Dp getDEFAULT_BASE_WIDTH() {
            return SpanUtil.f1343a;
        }

        public Companion() {
        }

        public final int calculateSpanCount(Dp dp, int i, Dp dp2, int i2) {
            Intrinsics.checkNotNullParameter(dp, "baseWidth");
            Intrinsics.checkNotNullParameter(dp2, "layoutGridWindowWidth");
            boolean z = true;
            if (i < 1) {
                z = false;
            }
            if (z) {
                return RangesKt.coerceAtLeast((int) (dp2.div(dp).getValue() * ((float) i)), i2);
            }
            throw new IllegalArgumentException("spanCountPerBaseWidth must be equal or greater than 1".toString());
        }
    }
}
