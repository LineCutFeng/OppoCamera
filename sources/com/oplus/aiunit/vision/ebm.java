package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Paint;
import android.view.View;
import android.widget.EditText;
import androidx.core.view.InputDeviceCompat;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: TimelineDebug.kt */
@SourceDebugExtension({"SMAP\nTimelineDebug.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,323:1\n1855#2,2:324\n*S KotlinDebug\n*F\n+ 1 TimelineDebug.kt\ncom/oplus/gallery/timelinepage/debug/TimelineDebug\n*L\n233#1:324,2\n*E\n"})
/* loaded from: classes10.dex */
public final class ebm {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f3624a = LazyKt.lazy(b.INSTANCE);
    public static final Integer[] b = {-16711936, -65536, -16776961, Integer.valueOf((int) InputDeviceCompat.SOURCE_ANY), Integer.valueOf((int) ViewCompat.MEASURED_STATE_MASK)};

    /* compiled from: TimelineDebug.kt */
    /* loaded from: classes10.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f3625a;
        public final EditText b;
        public final String c;
        public final int d;

        public a(String str, EditText editText, String str2, int i) {
            Intrinsics.checkNotNullParameter(str, "spKey");
            Intrinsics.checkNotNullParameter(editText, "view");
            Intrinsics.checkNotNullParameter(str2, "abilityKey");
            this.f3625a = str;
            this.b = editText;
            this.c = str2;
            this.d = i;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.areEqual(this.f3625a, aVar.f3625a) && Intrinsics.areEqual(this.b, aVar.b) && Intrinsics.areEqual(this.c, aVar.c) && this.d == aVar.d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int hashCode = this.b.hashCode();
            return Integer.hashCode(this.d) + nl.b(this.c, (hashCode + (this.f3625a.hashCode() * 31)) * 31, 31);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("ConfigEditView(spKey=");
            sb.append(this.f3625a);
            sb.append(", view=");
            sb.append(this.b);
            sb.append(", abilityKey=");
            sb.append(this.c);
            sb.append(", valueType=");
            return kj1.a(sb, this.d, ')');
        }
    }

    /* compiled from: TimelineDebug.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function0<Paint> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Paint invoke() {
            Paint paint = new Paint(5);
            paint.setStyle(Paint.Style.STROKE);
            paint.setTextAlign(Paint.Align.CENTER);
            paint.setTextSize(30.0f);
            return paint;
        }
    }

    public static final Paint a() {
        return (Paint) f3624a.getValue();
    }

    public static void b(View view, int i, String str, float f, ArrayList arrayList) {
        EditText editText = (EditText) view.findViewById(i);
        if (editText != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            editText.setText(String.valueOf(r8j.c(context, "pref_timeline_animation_debug", str, f)));
            arrayList.add(new a("pref_timeline_animation_debug", editText, str, 0));
        }
    }

    public static void c(View view, int i, String str, ArrayList arrayList) {
        EditText editText = (EditText) view.findViewById(i);
        if (editText != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            editText.setText(String.valueOf(r8j.d(context, "debug.personal.filter.config", str, -1)));
            arrayList.add(new a("debug.personal.filter.config", editText, str, 1));
        }
    }
}
