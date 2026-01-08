package com.oplus.gallery.addon.app;

import android.content.Context;
import android.os.Build;
import androidx.annotation.MainThread;
import com.oplus.aiunit.vision.q8j;
import com.oplus.aiunit.vision.s13;
import com.oplus.view.JankManager;
import java.util.LinkedHashSet;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OplusJankWrapper.kt */
/* loaded from: classes6.dex */
public final class OplusJankWrapper {

    /* renamed from: a  reason: collision with root package name */
    public static boolean f13292a;
    public static final LinkedHashSet b = new LinkedHashSet();

    /* compiled from: OplusJankWrapper.kt */
    /* JADX INFO: Failed to restore enum class, 'enum' modifier removed */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/oplus/gallery/addon/app/OplusJankWrapper$ScrollState;", "", "(Ljava/lang/String;I)V", "Drag", "Idle", "libsysapi_opporealmeDeviceallDomesticApilevelallRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ScrollState extends Enum<ScrollState> {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ ScrollState[] $VALUES;
        public static final ScrollState Drag = new ScrollState("Drag", 0);
        public static final ScrollState Idle = new ScrollState("Idle", 1);

        private static final /* synthetic */ ScrollState[] $values() {
            return new ScrollState[]{Drag, Idle};
        }

        static {
            ScrollState[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }

        private ScrollState(String str, int i) {
        }

        public static EnumEntries<ScrollState> getEntries() {
            return $ENTRIES;
        }

        public static ScrollState valueOf(String str) {
            return (ScrollState) Enum.valueOf(ScrollState.class, str);
        }

        public static ScrollState[] values() {
            return (ScrollState[]) $VALUES.clone();
        }
    }

    @MainThread
    public static void a(Context context, String str, boolean z, int i) {
        long j;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneDes");
        if (f13292a && Build.VERSION.SDK_INT >= 34) {
            StringBuilder b2 = s13.b("gfxSceneBegin sceneId:", i, " sceneDes:", str, " isWaitEnd:");
            b2.append(z);
            q8j.e("OplusJankWrapper", b2.toString());
            LinkedHashSet linkedHashSet = b;
            if (linkedHashSet.contains(Integer.valueOf(i))) {
                b(i, context);
            }
            linkedHashSet.add(Integer.valueOf(i));
            if (z) {
                j = 16;
            } else {
                j = 32;
            }
            JankManager.getInstance().gfxSceneBegin(context, i, str, j);
            StringBuilder b3 = s13.b("gfxSceneBegin end sceneId:", i, " sceneDes:", str, " isWaitEnd:");
            b3.append(z);
            q8j.e("OplusJankWrapper", b3.toString());
        }
    }

    @MainThread
    public static void b(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (f13292a && Build.VERSION.SDK_INT >= 34) {
            LinkedHashSet linkedHashSet = b;
            if (linkedHashSet.contains(Integer.valueOf(i))) {
                JankManager.getInstance().gfxSceneEnd(context, i);
                linkedHashSet.remove(Integer.valueOf(i));
                q8j.e("OplusJankWrapper", "gfxSceneEnd end sceneId:" + i);
            }
        }
    }

    @MainThread
    public static void c(Context context, int i, String str, ScrollState scrollState) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "sceneDes");
        Intrinsics.checkNotNullParameter(scrollState, "scrollState");
        if (f13292a) {
            LinkedHashSet linkedHashSet = b;
            if (!linkedHashSet.contains(Integer.valueOf(i)) && scrollState == ScrollState.Drag) {
                a(context, str, true, i);
            } else if (linkedHashSet.contains(Integer.valueOf(i)) && scrollState == ScrollState.Idle) {
                b(i, context);
            }
        }
    }
}
