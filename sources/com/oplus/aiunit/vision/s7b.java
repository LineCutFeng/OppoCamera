package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.widget.ruleview.RuleView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.internal.ProgressionUtilKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.apache.commons.io.FilenameUtils;

/* compiled from: InteractionManager.kt */
@SourceDebugExtension({"SMAP\nInteractionManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InteractionManager.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/InteractionManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,650:1\n1002#2,2:651\n*S KotlinDebug\n*F\n+ 1 InteractionManager.kt\ncom/oplus/gallery/videoeditorpage/widget/ruleview/InteractionManager\n*L\n499#1:651,2\n*E\n"})
/* loaded from: classes11.dex */
public final class s7b {

    /* renamed from: a  reason: collision with root package name */
    public final RuleView f9784a;
    public final List<q89> b;
    public final List<h3l> c;
    public final o7j d;
    public final List<p89> e;
    public float f;
    public int g;
    public int h;
    public float i;
    public float j;
    public int k;
    public int l;
    public int m;
    public boolean n;
    public boolean o;
    public long p;
    public float q = -1.0f;
    public int r;
    public boolean s;

    public s7b(RuleView ruleView, ArrayList arrayList, ArrayList arrayList2, o7j o7j, ArrayList arrayList3) {
        Intrinsics.checkNotNullParameter(ruleView, "ruleView");
        Intrinsics.checkNotNullParameter(arrayList, "gradationGapRules");
        Intrinsics.checkNotNullParameter(arrayList2, "specialGradations");
        Intrinsics.checkNotNullParameter(o7j, "ruleViewAttributes");
        Intrinsics.checkNotNullParameter(arrayList3, "longGradationPositionInfoList");
        this.f9784a = ruleView;
        this.b = arrayList;
        this.c = arrayList2;
        this.d = o7j;
        this.e = arrayList3;
    }

    public final void a() {
        cbe ruleChangedListener;
        float min = (float) Math.min(Math.max((double) this.j, 0.0d), (double) this.i);
        this.j = min;
        this.h = this.g;
        int c = c(min, false);
        this.g = c;
        this.f = ((float) c) / 10.0f;
        if (this.h != c && (ruleChangedListener = this.f9784a.getRuleChangedListener()) != null) {
            ruleChangedListener.a(this.f);
        }
    }

    public final float b(int i) {
        List<q89> list = this.b;
        float f = 0.0f;
        if (tj4.b(list)) {
            return 0.0f;
        }
        for (q89 q89 : list) {
            int i2 = (int) (q89.f8862a * 10.0f);
            int i3 = (int) (q89.b * 10.0f);
            o7j o7j = this.d;
            int i4 = q89.c;
            if (i <= i3) {
                return ((((float) (i - i2)) / ((float) o7j.t)) * ((float) i4)) + f;
            }
            f += (((float) (i3 - i2)) / ((float) o7j.t)) * ((float) i4);
        }
        return this.i;
    }

    public final int c(float f, boolean z) {
        int i;
        List<q89> list = this.b;
        if (tj4.b(list)) {
            return 0;
        }
        Iterator<q89> it = list.iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            o7j o7j = this.d;
            if (!hasNext) {
                return o7j.B;
            }
            q89 next = it.next();
            int i2 = (int) (next.f8862a * 10.0f);
            int i3 = (int) (next.b * 10.0f);
            int i4 = next.c;
            float f2 = (((float) (i3 - i2)) / ((float) o7j.t)) * ((float) i4);
            if (f <= f2) {
                float f3 = f / ((float) i4);
                if (z) {
                    i = Math.round(f3);
                } else {
                    i = (int) Math.floor((double) f3);
                }
                return Math.min(Math.max((i * o7j.t) + i2, i2), i3);
            }
            f -= f2;
        }
    }

    public final void d(int i, int i2, boolean z) {
        boolean z2;
        p89 p89;
        boolean z3;
        if (this.q >= 0.0f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2 && !this.s) {
            float f = this.j;
            float f2 = this.d.r;
            List<p89> list = this.e;
            if (list.isEmpty()) {
                kg8.b("RuleView", 3, "[findSnappingLongGradationInfo] longGradationPositionInfoList is empty");
            } else if (i == 0) {
                kg8.b("RuleView", 3, "[findSnappingLongGradationInfo] offsetX is zero");
            } else {
                Iterator<p89> it = list.iterator();
                while (it.hasNext()) {
                    p89 = it.next();
                    if (Math.abs(f - p89.f8380a) < f2) {
                        float f3 = p89.f8380a;
                        if (i >= 0 ? f <= f3 : f >= f3) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if (z3) {
                            break;
                        }
                    }
                }
            }
            p89 = null;
            if (p89 == null) {
                kg8.b("RuleView", 3, "[checkAndSnapToClosestLongGradation] checkAndSnapToLongGradation  no close LongGradationInfo");
                return;
            }
            this.r = bra.a(i);
            float f4 = (float) i2;
            float f5 = p89.f8380a;
            this.q = (f4 + f5) - this.j;
            if (!z) {
                this.j = f5;
            }
        }
    }

    public final void e() {
        o7j o7j = this.d;
        o7j.A = (int) (o7j.y * 10.0f);
        o7j.B = (int) (o7j.z * 10.0f);
        this.g = (int) (this.f * 10.0f);
        List<q89> list = this.b;
        if (!list.isEmpty()) {
            this.i = 0.0f;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<q89> it = list.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                int i = o7j.t;
                if (hasNext) {
                    q89 next = it.next();
                    int i2 = (int) (next.f8862a * 10.0f);
                    int i3 = (int) (next.b * 10.0f);
                    if (i2 <= i3) {
                        int i4 = i * o7j.p;
                        if (i4 > 0) {
                            int progressionLastElement = ProgressionUtilKt.getProgressionLastElement(i2, i3, i4);
                            int i5 = next.c;
                            if (i2 <= progressionLastElement) {
                                int i6 = i2;
                                while (true) {
                                    linkedHashMap.put(Float.valueOf(((((float) (i6 - i2)) / ((float) o7j.t)) * ((float) i5)) + this.i), Integer.valueOf(i6));
                                    if (i6 == progressionLastElement) {
                                        break;
                                    }
                                    i6 += i4;
                                }
                            }
                            for (h3l h3l : this.c) {
                                int i7 = (int) (h3l.f4905a * 10.0f);
                                if (i7 >= i2 && i7 <= i3) {
                                    linkedHashMap.put(Float.valueOf(((((float) (i7 - i2)) / ((float) o7j.t)) * ((float) i5)) + this.i), Integer.valueOf(i7));
                                }
                            }
                            this.i = ((((float) (i3 - i2)) / ((float) o7j.t)) * ((float) i5)) + this.i;
                        } else {
                            throw new IllegalArgumentException(ghc.a("Step must be positive, was: ", i4, FilenameUtils.EXTENSION_SEPARATOR));
                        }
                    } else {
                        throw new IllegalArgumentException("Invalid range: startNum (" + i2 + ") is greater than endNum (" + i3 + ')');
                    }
                } else {
                    List<p89> list2 = this.e;
                    list2.clear();
                    ArrayList arrayList = new ArrayList();
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        float floatValue = ((Number) entry.getKey()).floatValue();
                        int intValue = ((Number) entry.getValue()).intValue();
                        arrayList.add(new p89(floatValue, ((float) intValue) / 10.0f, intValue));
                    }
                    if (arrayList.size() > 1) {
                        CollectionsKt.sortWith(arrayList, new r7b());
                    }
                    list2.addAll(arrayList);
                    this.j = 0.0f;
                    for (q89 q89 : list) {
                        int i8 = (int) (q89.f8862a * 10.0f);
                        int i9 = (int) (q89.b * 10.0f);
                        int i10 = this.g;
                        int i11 = q89.c;
                        if (i10 <= i9) {
                            this.j = ((((float) (i10 - i8)) / ((float) i)) * ((float) i11)) + this.j;
                            return;
                        }
                        this.j = ((((float) (i9 - i8)) / ((float) o7j.t)) * ((float) i11)) + this.j;
                    }
                    return;
                }
            }
        }
    }
}
