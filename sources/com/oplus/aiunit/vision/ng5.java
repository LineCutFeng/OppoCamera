package com.oplus.aiunit.vision;

import android.graphics.Rect;
import com.oplus.gallery.photoeditor.editingvvm.detect.FaceState;
import com.oplus.gallery.photoeditor.editingvvm.detect.HasPersonState;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: DetectingVM.kt */
/* loaded from: classes10.dex */
public abstract class ng5 {

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class a extends ng5 {

        /* renamed from: a  reason: collision with root package name */
        public final FaceState f7586a;
        public final List<Rect> b;

        public a(FaceState faceState, List<Rect> list) {
            Intrinsics.checkNotNullParameter(faceState, "faceState");
            this.f7586a = faceState;
            this.b = list;
        }

        public final boolean equals(Object obj) {
            a aVar;
            if (this == obj) {
                return true;
            }
            if ((obj instanceof a) && this.f7586a == (aVar = (a) obj).f7586a && Intrinsics.areEqual(this.b, aVar.b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int hashCode = this.f7586a.hashCode() * 31;
            List<Rect> list = this.b;
            if (list == null) {
                i = 0;
            } else {
                i = list.hashCode();
            }
            return hashCode + i;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("Face(faceState=");
            sb.append(this.f7586a);
            sb.append(", faceRectList=");
            return irl.a(sb, this.b, ')');
        }
    }

    /* compiled from: DetectingVM.kt */
    /* loaded from: classes10.dex */
    public static final class b extends ng5 {

        /* renamed from: a  reason: collision with root package name */
        public final HasPersonState f7587a;

        public b(HasPersonState hasPersonState) {
            Intrinsics.checkNotNullParameter(hasPersonState, "hasPersonState");
            this.f7587a = hasPersonState;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof b) && this.f7587a == ((b) obj).f7587a) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f7587a.hashCode();
        }

        public final String toString() {
            return "Person(hasPersonState=" + this.f7587a + ')';
        }
    }
}
