package com.oplus.aiunit.vision;

import com.oplus.gallery.videoeditorpage.abilities.editengine.meicam.timeline.ITimeline;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Stack;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveInstanceInfo.kt */
/* loaded from: classes11.dex */
public final class vbj {

    /* renamed from: a  reason: collision with root package name */
    public final ITimeline f11184a;
    public final ITimeline b;
    public final Stack<sbj> c;
    public final Stack<sbj> d;
    public final Map<String, egn> e;

    public vbj(ITimeline iTimeline, ITimeline iTimeline2, Stack stack, Stack stack2, LinkedHashMap linkedHashMap) {
        Intrinsics.checkNotNullParameter(iTimeline, "currentTimeline");
        Intrinsics.checkNotNullParameter(iTimeline2, "basicTimeline");
        Intrinsics.checkNotNullParameter(stack, "undoStack");
        Intrinsics.checkNotNullParameter(stack2, "redoStack");
        Intrinsics.checkNotNullParameter(linkedHashMap, "videoInfoMap");
        this.f11184a = iTimeline;
        this.b = iTimeline2;
        this.c = stack;
        this.d = stack2;
        this.e = linkedHashMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vbj)) {
            return false;
        }
        vbj vbj = (vbj) obj;
        if (Intrinsics.areEqual(this.f11184a, vbj.f11184a) && Intrinsics.areEqual(this.b, vbj.b) && Intrinsics.areEqual(this.c, vbj.c) && Intrinsics.areEqual(this.d, vbj.d) && Intrinsics.areEqual(this.e, vbj.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        return this.e.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f11184a.hashCode() * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveInstanceInfo(currentTimeline=");
        sb.append(this.f11184a);
        sb.append(", basicTimeline=");
        sb.append(this.b);
        sb.append(", undoStack=");
        sb.append(this.c);
        sb.append(", redoStack=");
        sb.append(this.d);
        sb.append(", videoInfoMap=");
        return q15.b(sb, this.e, ')');
    }
}
